package com.crosemont.workouttracker.model


// Modèle représentant le profil de l'utilisateur
data class Profil(
    val id: Long = 0,       // Clé primaire SQLite
    val nom: String,
    val poids_kg: Double,
    val age: Int,
    val sexe: String        // Valeurs attendues : "H" ou "F"
)