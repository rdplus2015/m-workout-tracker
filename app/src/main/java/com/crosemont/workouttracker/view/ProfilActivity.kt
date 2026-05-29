// Certaines parties de ce fichier ont été développées avec l'aide de l'IA (Claude, Anthropic)
package com.crosemont.workouttracker.view

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.crosemont.workouttracker.contract.ProfilContract
import com.crosemont.workouttracker.databinding.ActivityProfilBinding
import com.crosemont.workouttracker.model.Profil
import com.crosemont.workouttracker.model.database.WorkoutRepository
import com.crosemont.workouttracker.presenter.ProfilPresenter
import com.crosemont.workouttracker.R
import androidx.appcompat.app.AppCompatDelegate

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
            presenter.sauvegarderProfil(
                nom = binding.editNom.text.toString(),
                poidsTexte = binding.editPoids.text.toString(),
                dateNaissanceTexte = binding.editDateNaissance.text.toString(),
                sexeId = binding.radioGroupSexe.checkedRadioButtonId,
                idHomme = binding.radioHomme.id,
                idFemme = binding.radioFemme.id,
                idAutre = binding.radioAutre.id
            )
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
        binding.editPoids.setText(if (profil.poids_lbs > 0) profil.poids_lbs.toString() else "")
        binding.editDateNaissance.setText(profil.dateNaissance)

        when (profil.sexe) {
            Profil.SEXE_HOMME -> binding.radioHomme.isChecked = true
            Profil.SEXE_FEMME -> binding.radioFemme.isChecked = true
            Profil.SEXE_AUTRE -> binding.radioAutre.isChecked = true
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
        val poidsText = if (profil.poids_lbs > 0) "${profil.poids_lbs} lbs" else "— lbs"
        val dateText = if (profil.dateNaissance.isNotBlank()) profil.dateNaissance else "—"
        binding.txtResumeInfos.text = "$poidsText · $dateText"
    }

    override fun afficherErreur(message: ProfilContract.MessageErreur) {
        val texte = when (message) {
            ProfilContract.MessageErreur.NomVide -> getString(R.string.erreur_profil_nom_vide)
            ProfilContract.MessageErreur.PoidsInvalide -> getString(R.string.erreur_profil_poids_invalide)
            ProfilContract.MessageErreur.DateNaissanceInvalide -> getString(R.string.erreur_profil_date_invalide)
        }
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show()
    }
}