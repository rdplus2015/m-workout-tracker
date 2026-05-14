package com.crosemont.workouttracker.model


// Modèle représentant un exercice dans une séance
data class DetailSeance(
    val id: Long = 0,               // Clé primaire SQLite
    val seance_id: Long,            // Clé étrangère vers Seance
    val nom: String,
    val series: Int,
    val repetitions: Int,
    val poids_kg: Double? = null    // null si exercice au poids du corps
)