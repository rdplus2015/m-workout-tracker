// Note : certaines fonctions ont été écrites avec l'aide de l'IA (Claude IA)

package com.crosemont.workouttracker.presenter

import com.crosemont.workouttracker.contract.StatsContract
import com.crosemont.workouttracker.model.StatistiqueExercice
import com.crosemont.workouttracker.model.database.WorkoutRepository
import com.crosemont.workouttracker.model.preferences.WorkoutSettings

// Orchestre la logique de l'écran Statistiques
class StatsPresenter(
    private val vue: StatsContract.View,
    private val repository: WorkoutRepository,
    private val settings: WorkoutSettings
) : StatsContract.Presenter {

    // Liste en mémoire pour le filtrage sans aller en BD
    private var statsEnMemoire: List<StatistiqueExercice> = emptyList()

    override fun chargerStats() {
        val poidsEtRepsParExercice = repository.getMeilleursPoidsEtRepsParExercice()

        if (poidsEtRepsParExercice.isEmpty()) {
            vue.afficherErreur(StatsContract.MessageErreur.AucunResultat)
            return
        }

        val caloriesParExercice = repository.getCaloriesParExercice()

        // Formule 1RM d'Epley : poids x (1 + reps / 30.0) avec les vraies reps de l'exercice
        statsEnMemoire = poidsEtRepsParExercice.map { (nom, poidsEtReps) ->
            val (poids, reps) = poidsEtReps
            StatistiqueExercice(
                nomExercice = nom,
                meilleurPoids = poids,
                unRM = poids * (1 + reps / 30.0),
                caloriesBrulees = caloriesParExercice[nom] ?: 0.0
            )
        }

        // Appliquer le filtre sauvegardé au chargement
        val filtreSauvegarde = settings.triStats
        if (filtreSauvegarde.isNotBlank()) {
            vue.afficherFiltre(filtreSauvegarde)
            filtrerParExercice(filtreSauvegarde)
        } else {
            vue.afficherStats(statsEnMemoire)
        }
    }

    override fun filtrerParExercice(nom: String) {
        // Sauvegarde du critère de tri via WorkoutSettings
        settings.triStats = nom

        val resultats = if (nom.isBlank()) {
            statsEnMemoire
        } else {
            statsEnMemoire.filter {
                it.nomExercice.contains(nom, ignoreCase = true)
            }
        }

        if (resultats.isEmpty()) {
            vue.afficherErreur(StatsContract.MessageErreur.AucunResultat)
            return
        }

        vue.afficherStats(resultats)
    }

    override fun chargerTotaux() {
        val totalSeances = repository.compterSeances()
        val totalExercices = repository.getMeilleursPoidsEtRepsParExercice().size
        vue.afficherTotaux(totalSeances, totalExercices)
    }
}