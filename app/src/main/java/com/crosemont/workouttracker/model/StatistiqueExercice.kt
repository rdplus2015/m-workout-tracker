package com.crosemont.workouttracker.model

// Représente les statistiques calculées pour un exercice
data class StatistiqueExercice(
    val nomExercice: String,
    val meilleurPoids: Double,
    val unRM: Double,
    val caloriesBrulees: Double
)