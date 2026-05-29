package com.crosemont.workouttracker.contract

import com.crosemont.workouttracker.model.Profil

// Contrat MVP pour l'écran Profil utilisateur
interface ProfilContract {

    sealed class MessageErreur {
        data object NomVide : MessageErreur()
        data object PoidsInvalide : MessageErreur()
        data object DateNaissanceInvalide : MessageErreur()
    }

    interface View {
        fun afficherProfil(profil: Profil)
        fun afficherErreur(message: MessageErreur)
    }

    interface Presenter {
        fun chargerProfil()
        fun sauvegarderProfil(
            nom: String,
            poidsTexte: String,
            dateNaissanceTexte: String,
            sexeId: Int,
            idHomme: Int,
            idFemme: Int,
            idAutre: Int
        )
    }
}