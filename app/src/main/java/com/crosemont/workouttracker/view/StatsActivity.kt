// Certaines parties de ce fichier ont été développées avec l'aide de l'IA (Claude, Anthropic)
package com.crosemont.workouttracker.view

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.crosemont.workouttracker.R
import com.crosemont.workouttracker.contract.StatsContract
import com.crosemont.workouttracker.databinding.ActivityStatsBinding
import com.crosemont.workouttracker.model.StatistiqueExercice
import com.crosemont.workouttracker.model.database.WorkoutRepository
import com.crosemont.workouttracker.model.preferences.WorkoutSettings
import com.crosemont.workouttracker.presenter.StatsPresenter

// Écran 3b — Statistiques
class StatsActivity : AppCompatActivity(), StatsContract.View {

    private lateinit var binding: ActivityStatsBinding
    private lateinit var presenter: StatsContract.Presenter
    private lateinit var adapter: StatsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStatsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { finish() }

        val repository = WorkoutRepository(this)
        val settings = WorkoutSettings(this)
        presenter = StatsPresenter(this, repository, settings)

        adapter = StatsAdapter(emptyList())
        binding.recyclerStats.layoutManager = LinearLayoutManager(this)
        binding.recyclerStats.adapter = adapter

        presenter.chargerStats()
        presenter.chargerTotaux()

        val filtreSauvegarde = settings.triStats
        if (filtreSauvegarde.isNotBlank()) {
            binding.editFiltreExercice.setText(filtreSauvegarde)
            presenter.filtrerParExercice(filtreSauvegarde)
        }


        binding.editFiltreExercice.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                presenter.filtrerParExercice(s.toString())
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }

    override fun afficherTotaux(seances: Int, exercices: Int) {
        binding.txtTotalSeances.text = seances.toString()
        binding.txtTotalExercices.text = exercices.toString()
    }

    override fun afficherStats(liste: List<StatistiqueExercice>) {
        adapter.mettreAJour(liste)
    }

    override fun afficherErreur(message: StatsContract.MessageErreur) {
        val texte = when (message) {
            StatsContract.MessageErreur.ErreurChargement -> getString(R.string.erreur_stats_chargement)
            StatsContract.MessageErreur.AucunResultat -> getString(R.string.erreur_stats_aucun_resultat)
        }
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show()
    }
}