package com.crosemont.workouttracker.contract

import com.crosemont.workouttracker.model.DetailSeance
import com.crosemont.workouttracker.model.Seance

// Contrat MVP pour l'écran Détail d'une séance
interface DetailSeanceContract {

    sealed class MessageErreur {
        data object NomVide : MessageErreur()
        data object DureeInvalide : MessageErreur()
        data object NomExerciceVide : MessageErreur()
    }

    interface View {
        fun afficherSeance(seance: Seance)
        fun afficherExercices(liste: List<DetailSeance>)
        fun afficherErreur(message: MessageErreur)
        fun fermerEcran()
    }

    interface Presenter {
        fun chargerSeance(id: Long)
        fun sauvegarderSeance(nom: String, date: String, dureeTexte: String)
        fun ajouterExercice(nom: String, seriesTexte: String, repsTexte: String, poidsTexte: String)
        fun supprimerExercice(id: Long)
    }
}