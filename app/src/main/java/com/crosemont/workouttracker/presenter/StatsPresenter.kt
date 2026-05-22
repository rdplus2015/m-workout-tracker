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
        val poidsParExercice = repository.getMeilleursPoidsParExercice()

        if (poidsParExercice.isEmpty()) {
            vue.afficherErreur(StatsContract.MessageErreur.AucunResultat)
            return
        }

        // Conversion Map<nom, poids>  List<StatistiqueExercice>
        // Formule 1RM de Epley : poids x (1 + reps / 30.0)
        // Approximation : reps fixé à 10 car non disponible dans la Map
        val caloriesParExercice = repository.getCaloriesParExercice()

        statsEnMemoire = poidsParExercice.map { (nom, poids) ->
            StatistiqueExercice(
                nomExercice = nom,
                meilleurPoids = poids,
                unRM = poids * (1 + 10 / 30.0),
                caloriesBrulees = caloriesParExercice[nom] ?: 0.0
            )
        }
        vue.afficherStats(statsEnMemoire)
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
        val totalExercices = repository.getMeilleursPoidsParExercice().size
        vue.afficherTotaux(totalSeances, totalExercices)
    }
}