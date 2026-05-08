package com.crosemont.workouttracker.contract

import com.crosemont.workouttracker.model.Profil

// Contrat MVP pour l'écran Profil utilisateur
interface ProfilContract {

    interface View {
        fun afficherProfil(profil: Profil)
        fun afficherErreur(message: String)
    }

    interface Presenter {
        fun chargerProfil()
        fun sauvegarderProfil(nom: String, poids: Double, age: Int, sexe: String)
    }
}