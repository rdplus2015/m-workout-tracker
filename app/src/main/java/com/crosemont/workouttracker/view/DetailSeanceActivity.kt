// Certaines parties de ce fichier ont été développées avec l'aide de l'IA (Claude, Anthropic)
package com.crosemont.workouttracker.view

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.crosemont.workouttracker.contract.DetailSeanceContract
import com.crosemont.workouttracker.databinding.ActivityDetailSeanceBinding
import com.crosemont.workouttracker.model.DetailSeance
import com.crosemont.workouttracker.model.Seance
import com.crosemont.workouttracker.model.database.WorkoutRepository
import com.crosemont.workouttracker.R
import com.crosemont.workouttracker.presenter.DetailSeancePresenter
import java.util.Calendar

// Écran 2- Détail d'une séance
class DetailSeanceActivity : AppCompatActivity(), DetailSeanceContract.View {

    private lateinit var binding: ActivityDetailSeanceBinding
    private lateinit var presenter: DetailSeanceContract.Presenter
    private lateinit var adapter: ExerciceAdapter
    private var seanceId: Long = -1L

    // onCreate - inflation du layout, initialisation des vues
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailSeanceBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { finish() }

        // Récupération de l'extra passé par Intent
        seanceId = intent.getLongExtra("SEANCE_ID", -1L)

        val repository = WorkoutRepository(this)
        presenter = DetailSeancePresenter(this, repository)

        // RecyclerView + Adapter + LayoutManager
        adapter = ExerciceAdapter(emptyList()) { exercice ->
            presenter.supprimerExercice(exercice.id)
        }
        binding.recyclerExercices.layoutManager = LinearLayoutManager(this)
        binding.recyclerExercices.adapter = adapter

        // Mode édition : charger la séance existante
        if (seanceId != -1L) {
            presenter.chargerSeance(seanceId)
        }

        // DatePickerDialog pour la date
        binding.editDateSeance.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, annee, mois, jour ->
                    binding.editDateSeance.setText(
                        String.format("%04d-%02d-%02d", annee, mois + 1, jour)
                    )
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // Bouton Sauvegarder - délègue au Présentateur
        binding.btnSauvegarderSeance.setOnClickListener {
            val nom = binding.editNomSeance.text.toString()
            val date = binding.editDateSeance.text.toString()
            val duree = binding.editDureeSeance.text.toString().toIntOrNull() ?: 0
            presenter.sauvegarderSeance(nom, date, duree)
        }

        // Bouton afficher le formulaire d'ajout d'exercice
        binding.btnAfficherFormulaireExercice.setOnClickListener {
            binding.carteFormulaireExercice.visibility = View.VISIBLE
            binding.btnAfficherFormulaireExercice.visibility = View.GONE
            binding.carteFormulaireExercice.post {
                binding.scrollView.smoothScrollTo(0, binding.carteFormulaireExercice.bottom)
            }
        }

        // Bouton Annuler dans le formulaire
        binding.btnAnnulerExercice.setOnClickListener {
            binding.carteFormulaireExercice.visibility = View.GONE
            binding.btnAfficherFormulaireExercice.visibility = View.VISIBLE
            viderFormulaireExercice()
        }

        // Bouton Valider l'ajout d'exercice
        binding.btnValiderExercice.setOnClickListener {
            val nom = binding.editNomExercice.text.toString()
            val series = binding.editSeries.text.toString().toIntOrNull() ?: 0
            val reps = binding.editRepetitions.text.toString().toIntOrNull() ?: 0
            val poids = binding.editPoidsExercice.text.toString().toDoubleOrNull()
            presenter.ajouterExercice(nom, series, reps, poids)
            binding.carteFormulaireExercice.visibility = View.GONE
            binding.btnAfficherFormulaireExercice.visibility = View.VISIBLE
            viderFormulaireExercice()
        }

        // Restauration après rotation d'écran
        savedInstanceState?.let {
            binding.editNomSeance.setText(it.getString("nom_seance", ""))
            binding.editDateSeance.setText(it.getString("date_seance", ""))
            binding.editDureeSeance.setText(it.getString("duree_seance", ""))
        }
    }

    // Sauvegarde avant destruction (rotation, mise en arrière-plan)
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("nom_seance", binding.editNomSeance.text.toString())
        outState.putString("date_seance", binding.editDateSeance.text.toString())
        outState.putString("duree_seance", binding.editDureeSeance.text.toString())
    }

    //  Implémentation de DetailSeanceContract.View

    override fun afficherSeance(seance: Seance) {
        binding.editNomSeance.setText(seance.nom)
        binding.editDateSeance.setText(seance.date)
        binding.editDureeSeance.setText(seance.duree_min.toString())
    }

    override fun afficherExercices(liste: List<DetailSeance>) {
        adapter.mettreAJour(liste)
    }

    override fun afficherErreur(message: DetailSeanceContract.MessageErreur) {
        val texte = when (message) {
            DetailSeanceContract.MessageErreur.NomVide -> getString(R.string.erreur_nom_vide)
            DetailSeanceContract.MessageErreur.DureeInvalide -> getString(R.string.erreur_duree_invalide)
            DetailSeanceContract.MessageErreur.NomExerciceVide -> getString(R.string.erreur_nom_exercice_vide)
        }
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show()
    }

    override fun fermerEcran() {
        finish()
    }

    private fun viderFormulaireExercice() {
        binding.editNomExercice.text?.clear()
        binding.editSeries.text?.clear()
        binding.editRepetitions.text?.clear()
        binding.editPoidsExercice.text?.clear()
    }
}