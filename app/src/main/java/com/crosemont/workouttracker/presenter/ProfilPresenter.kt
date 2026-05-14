// Note : certaines fonctions ont été écrites avec l'aide de l'IA (Claude AI)

package com.crosemont.workouttracker.presenter

import com.crosemont.workouttracker.contract.ProfilContract
import com.crosemont.workouttracker.model.Profil
import com.crosemont.workouttracker.model.database.WorkoutRepository

// Logique de l'écran Profil utilisateur


class ProfilPresenter(
    private val vue: ProfilContract.View,
    private val repository: WorkoutRepository
) : ProfilContract.Presenter {

    override fun chargerProfil() {
        val profil = repository.obtenirProfil()
        if (profil == null) {
            // Aucun profil enregistré: afficher un profil vide par défaut
            vue.afficherProfil(Profil(nom = "", poids_kg = 0.0, age = 0, sexe = ""))
        } else {
            vue.afficherProfil(profil)
        }
    }

    // Validation
    override fun sauvegarderProfil(nom: String, poids: Double, age: Int, sexe: String) {
        if (nom.isBlank()) {
            vue.afficherErreur(ProfilContract.MessageErreur.NomVide)
            return
        }
        if (poids <= 0) {
            vue.afficherErreur(ProfilContract.MessageErreur.PoidsInvalide)
            return
        }
        if (age <= 0) {
            vue.afficherErreur(ProfilContract.MessageErreur.AgeInvalide)
            return
        }

        val profil = Profil(nom = nom, poids_kg = poids, age = age, sexe = sexe)
        repository.insererOuMettreAJourProfil(profil)
        vue.afficherProfil(profil)
    }
}