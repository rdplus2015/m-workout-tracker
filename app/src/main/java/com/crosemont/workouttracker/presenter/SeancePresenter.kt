// Note : certaines fonctions ont été écrites avec l'aide de l'IA (Claude AI)

package com.crosemont.workouttracker.presenter

import com.crosemont.workouttracker.contract.SeanceContract
import com.crosemont.workouttracker.model.database.WorkoutRepository

// Orchestre la logique de l'écran Liste des séances

class SeancePresenter(
    private val vue: SeanceContract.View,
    private val repository: WorkoutRepository
) : SeanceContract.Presenter {
    override fun chargerSeances() {
        val seances = repository.obtenirToutesSeances()
        vue.afficherSeances(seances)
    }

    override fun supprimerSeance(id: Long) {
        repository.supprimerSeance(id)
        chargerSeances() // Recharge la liste après suppression
    }

    override fun rechercherSeance(nom: String) {
        val seances = if (nom.isBlank()) {
            repository.obtenirToutesSeances()
        } else {
            repository.rechercherSeances(nom)
        }
        vue.afficherSeances(seances)
    }
}