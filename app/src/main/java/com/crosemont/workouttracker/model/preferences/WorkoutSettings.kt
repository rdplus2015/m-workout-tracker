// Encapsule toutes les préférences de l'application
// Code généré à l'aide de Claude IA

package com.crosemont.workouttracker.model.preferences

import android.content.Context


class WorkoutSettings(context: Context) {

    companion object {
        private const val PREFS_NAME = "workout_prefs"
        private const val CLE_TRI_STATS = "pref_tri_stats"
    }

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Critère de tri sélectionné dans l'écran Statistiques
    var triStats: String
        get() = prefs.getString(CLE_TRI_STATS, "nom") ?: "nom"
        set(value) = prefs.edit().putString(CLE_TRI_STATS, value).apply()
}