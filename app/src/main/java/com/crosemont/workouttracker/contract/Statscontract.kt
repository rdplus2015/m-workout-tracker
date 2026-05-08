package com.crosemont.workouttracker.contract

// Contrat MVP pour l'écran Statistiques
interface StatsContract {

    interface View {
        fun afficherStats(liste: List<String>)
        fun afficherErreur(message: String)
    }

    interface Presenter {
        fun chargerStats()
        fun filtrerParExercice(nom: String)
    }
}