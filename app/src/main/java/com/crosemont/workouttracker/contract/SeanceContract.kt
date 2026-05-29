package com.crosemont.workouttracker.contract

import com.crosemont.workouttracker.model.Seance

// Contrat MVP pour l'écran Liste des séances
interface SeanceContract {

    sealed class MessageErreur {
        data object ErreurChargement : MessageErreur()
        data object ErreurSuppression : MessageErreur()
        data object AucunResultat : MessageErreur()
    }

    // Présentateur peut demander à la Vue :
    interface View {
        fun afficherSeances(liste: List<Seance>)
        fun afficherErreur(message: MessageErreur)
        fun naviguerVersDetail(seanceId: Long)
    }

    // Vue peut demander au Présentateur :
    interface Presenter {
        fun chargerSeances()
        fun supprimerSeance(id: Long)
        fun rechercherSeance(nom: String)
    }
}