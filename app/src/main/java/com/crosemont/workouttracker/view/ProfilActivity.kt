// Certaines parties de ce fichier ont été développées avec l'aide de l'IA (Claude, Anthropic)
package com.crosemont.workouttracker.view

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.crosemont.workouttracker.contract.ProfilContract
import com.crosemont.workouttracker.databinding.ActivityProfilBinding
import com.crosemont.workouttracker.model.Profil
import com.crosemont.workouttracker.model.database.WorkoutRepository
import com.crosemont.workouttracker.R
import androidx.appcompat.app.AppCompatDelegate
import com.crosemont.workouttracker.presenter.ProfilPresenter

// Écran 3a - Profil utilisateur
class ProfilActivity : AppCompatActivity(), ProfilContract.View {

    private lateinit var binding: ActivityProfilBinding
    private lateinit var presenter: ProfilContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { finish() }

        val repository = WorkoutRepository(this)
        presenter = ProfilPresenter(this, repository)

        presenter.chargerProfil()

        // Bouton Sauvegarder
        binding.btnSauvegarderProfil.setOnClickListener {
            val nom = binding.editNom.text.toString()
            val poids = binding.editPoids.text.toString().toDoubleOrNull() ?: 0.0
            val age = binding.editAge.text.toString().toIntOrNull() ?: 0

            // RadioGroup pour sélection du sexe
            val sexe = when (binding.radioGroupSexe.checkedRadioButtonId) {
                binding.radioHomme.id -> "Homme"
                binding.radioFemme.id -> "Femme"
                else -> ""
            }

            presenter.sauvegarderProfil(nom, poids, age, sexe)
        }

        // Switch dark mode
        val estSombre = AppCompatDelegate.getDefaultNightMode() ==
                AppCompatDelegate.MODE_NIGHT_YES
        binding.switchDarkMode.isChecked = estSombre

        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }

    // Implémentation de ProfilContract.View

    override fun afficherProfil(profil: Profil) {
        binding.editNom.setText(profil.nom)
        binding.editPoids.setText(if (profil.poids_kg > 0) profil.poids_kg.toString() else "")
        binding.editAge.setText(if (profil.age > 0) profil.age.toString() else "")

        when (profil.sexe) {
            "Homme" -> binding.radioHomme.isChecked = true
            "Femme" -> binding.radioFemme.isChecked = true
        }

        // Avatar — initiales du nom
        val initiales = profil.nom
            .split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
        binding.txtAvatar.text = if (initiales.isNotBlank()) initiales else "?"

        // Résumé sous l'avatar
        binding.txtNomResume.text = if (profil.nom.isNotBlank()) profil.nom else "—"
        val poidsText = if (profil.poids_kg > 0) "${profil.poids_kg} kg" else "— kg"
        val ageText = if (profil.age > 0) "${profil.age} ans" else "— ans"
        binding.txtResumeInfos.text = "$poidsText · $ageText"
    }

    override fun afficherErreur(message: ProfilContract.MessageErreur) {
        val texte = when (message) {
            ProfilContract.MessageErreur.NomVide -> getString(R.string.erreur_profil_nom_vide)
            ProfilContract.MessageErreur.PoidsInvalide -> getString(R.string.erreur_profil_poids_invalide)
            ProfilContract.MessageErreur.AgeInvalide -> getString(R.string.erreur_profil_age_invalide)
        }
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show()
    }
}