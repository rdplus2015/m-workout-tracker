package com.crosemont.workouttracker.presenter

import com.crosemont.workouttracker.contract.DetailSeanceContract
import com.crosemont.workouttracker.model.DetailSeance
import com.crosemont.workouttracker.model.Seance
import com.crosemont.workouttracker.model.database.WorkoutRepository

// Important : certaines fonctions ont été développées avec l’aide de l’intelligence artificielle Gemini de Google.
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

    // Sauvegarde une nouvelle séance
    override fun sauvegarderSeance(nom: String, date: String, duree: Int) {

        // Validation du nom
        if (nom.isBlank()) {
            vue.afficherErreur(DetailSeanceContract.MessageErreur.NomVide)
            return
        }

        // Validation de la durée
        if (duree < 0) {
            vue.afficherErreur(DetailSeanceContract.MessageErreur.DureeInvalide)
            return
        }

        val seance = Seance(
            nom = nom,
            date = date,
            duree_min = duree
        )

        repository.insererSeance(seance)

        vue.fermerEcran()
    }

    // Ajoute un exercice à la séance courante
    override fun ajouterExercice(
        nom: String,
        series: Int,
        reps: Int,
        poids: Double?
    ) {

        // Validation du nom de l'exercice
        if (nom.isBlank()) {
            vue.afficherErreur(DetailSeanceContract.MessageErreur.NomExerciceVide)
            return
        }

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