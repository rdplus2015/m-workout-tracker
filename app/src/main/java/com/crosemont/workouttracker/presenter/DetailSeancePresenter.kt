// Important : certaines fonctions ont été développées avec l'aide de l'intelligence artificielle Gemini de Google.

package com.crosemont.workouttracker.presenter

import com.crosemont.workouttracker.contract.DetailSeanceContract
import com.crosemont.workouttracker.model.DetailSeance
import com.crosemont.workouttracker.model.Seance
import com.crosemont.workouttracker.model.database.WorkoutRepository

// Gère la logique métier de l'écran détail d'une séance
class DetailSeancePresenter(
    private val vue: DetailSeanceContract.View,
    private val repository: WorkoutRepository
) : DetailSeanceContract.Presenter {

    // ID de la séance actuellement ouverte
    private var seanceIdCourant: Long = 0

    // Charge une séance et ses exercices
    override fun chargerSeance(id: Long) {
        seanceIdCourant = id

        val seance = repository.obtenirSeanceParId(id)
        if (seance == null) return

        val exercices = repository.obtenirExercicesDeSeance(id)

        vue.afficherSeance(seance)
        vue.afficherExercices(exercices)
    }

    // Conversion et validation des données brutes, puis sauvegarde de la séance
    override fun sauvegarderSeance(nom: String, date: String, dureeTexte: String) {
        if (nom.isBlank()) {
            vue.afficherErreur(DetailSeanceContract.MessageErreur.NomVide)
            return
        }
        val duree = dureeTexte.toIntOrNull() ?: 0
        if (duree < 0) {
            vue.afficherErreur(DetailSeanceContract.MessageErreur.DureeInvalide)
            return
        }

        if (seanceIdCourant == 0L) {
            // Mode création - nouvelle séance
            val seance = Seance(nom = nom, date = date, duree_min = duree)
            repository.insererSeance(seance)
        } else {
            // Mode modification - séance existante
            val seance = Seance(id = seanceIdCourant, nom = nom, date = date, duree_min = duree)
            repository.mettreAJourSeance(seance)
        }

        vue.fermerEcran()
    }

    // Conversion et validation des données brutes, puis ajout de l'exercice
    override fun ajouterExercice(nom: String, seriesTexte: String, repsTexte: String, poidsTexte: String) {
        if (nom.isBlank()) {
            vue.afficherErreur(DetailSeanceContract.MessageErreur.NomExerciceVide)
            return
        }
        val series = seriesTexte.toIntOrNull() ?: 0
        val reps = repsTexte.toIntOrNull() ?: 0
        val poids = poidsTexte.toDoubleOrNull()

        val exercice = DetailSeance(
            seance_id = seanceIdCourant,
            nom = nom,
            series = series,
            repetitions = reps,
            poids_kg = poids
        )

        repository.insererExercice(exercice)

        // Recharge les données pour rafraîchir l'affichage
        chargerSeance(seanceIdCourant)
    }

    // Supprime un exercice de la séance
    override fun supprimerExercice(id: Long) {
        repository.supprimerExercice(id)

        // Recharge la liste après suppression
        chargerSeance(seanceIdCourant)
    }
}