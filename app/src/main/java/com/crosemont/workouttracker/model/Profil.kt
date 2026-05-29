package com.crosemont.workouttracker.model

// Modèle représentant le profil de l'utilisateur
data class Profil(
    val id: Long = 0,           // Clé primaire SQLite
    val nom: String,
    val poids_lbs: Double,      // Poids en livres
    val dateNaissance: String,  // Format ISO : YYYY-MM-DD
    val sexe: String            // Valeurs attendues : SEXE_HOMME, SEXE_FEMME ou SEXE_AUTRE
) {
    companion object {
        const val SEXE_HOMME = "Homme"
        const val SEXE_FEMME = "Femme"
        const val SEXE_AUTRE = "Autre"
    }
}