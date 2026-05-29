package com.crosemont.workouttracker.contract

import com.crosemont.workouttracker.model.StatistiqueExercice

// Contrat MVP pour l'écran Statistiques
interface StatsContract {

    sealed class MessageErreur {
        data object ErreurChargement : MessageErreur()
        data object AucunResultat : MessageErreur()
    }

    interface View {
        fun afficherStats(liste: List<StatistiqueExercice>)
        fun afficherErreur(message: MessageErreur)
        fun afficherTotaux(seances: Int, exercices: Int)
        fun afficherFiltre(filtre: String)
    }

    interface Presenter {
        fun chargerStats()
        fun filtrerParExercice(nom: String)
        fun chargerTotaux()
    }
}