package com.crosemont.workouttracker.model

// Modèle représentant une séance d'entraînement
data class Seance(
    val id: Long = 0,           // Clé primaire SQLite
    val nom: String,
    val date: String,           // Format : YYYY-MM-DD
    val duree_min: Int = 0      // Durée en minutes
)
