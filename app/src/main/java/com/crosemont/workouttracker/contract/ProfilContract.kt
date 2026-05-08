package com.crosemont.workouttracker.contract

import com.crosemont.workouttracker.model.Profil

// Contrat MVP pour l'écran Profil utilisateur
interface ProfilContract {

    sealed class MessageErreur {
        data object NomVide : MessageErreur()
        data object PoidsInvalide : MessageErreur()
        data object AgeInvalide : MessageErreur()
    }

    interface View {
        fun afficherProfil(profil: Profil)
        fun afficherErreur(message: MessageErreur)
    }

    interface Presenter {
        fun chargerProfil()
        fun sauvegarderProfil(nom: String, poids: Double, age: Int, sexe: String)
    }
}