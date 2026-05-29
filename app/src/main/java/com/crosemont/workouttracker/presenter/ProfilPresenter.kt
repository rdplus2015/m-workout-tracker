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
            vue.afficherProfil(Profil(nom = "", poids_lbs = 0.0, dateNaissance = "", sexe = ""))
        } else {
            vue.afficherProfil(profil)
        }
    }

    // Validation et conversion des données brutes de la Vue
    override fun sauvegarderProfil(
        nom: String,
        poidsTexte: String,
        dateNaissanceTexte: String,
        sexeId: Int,
        idHomme: Int,
        idFemme: Int,
        idAutre: Int
    ) {
        if (nom.isBlank()) {
            vue.afficherErreur(ProfilContract.MessageErreur.NomVide)
            return
        }
        val poids = poidsTexte.toDoubleOrNull() ?: 0.0
        if (poids <= 0) {
            vue.afficherErreur(ProfilContract.MessageErreur.PoidsInvalide)
            return
        }
        // Validation de la date de naissance - format attendu : YYYY-MM-DD
        // Regex compatible API 24+ (java.time requiert API 26)
        val regexDate = Regex("""^\d{4}-\d{2}-\d{2}$""")
        if (dateNaissanceTexte.isBlank() || !regexDate.matches(dateNaissanceTexte)) {
            vue.afficherErreur(ProfilContract.MessageErreur.DateNaissanceInvalide)
            return
        }

        val sexe = when (sexeId) {
            idHomme -> Profil.SEXE_HOMME
            idFemme -> Profil.SEXE_FEMME
            idAutre -> Profil.SEXE_AUTRE
            else -> ""
        }

        val profil = Profil(nom = nom, poids_lbs = poids, dateNaissance = dateNaissanceTexte, sexe = sexe)
        repository.insererOuMettreAJourProfil(profil)
        vue.afficherProfil(profil)
    }
}