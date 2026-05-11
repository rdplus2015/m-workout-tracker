package com.crosemont.workouttracker.model.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// Gère la création et la migration de la base de données SQLite
class WorkoutDbHelper(context: Context) : SQLiteOpenHelper(
    context, DATABASE_NAME, null, DATABASE_VERSION
) {
    companion object {
        const val DATABASE_NAME = "workout.db"
        const val DATABASE_VERSION = 1
    }

    // Appelée UNE SEULE FOIS au premier lancement
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE profil (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nom TEXT NOT NULL,
                poids_kg REAL NOT NULL,
                age INTEGER NOT NULL,
                sexe TEXT NOT NULL
            )
        """.trimIndent())
        db.execSQL("""
            CREATE TABLE seances (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nom TEXT NOT NULL,
                date TEXT NOT NULL,
                duree_min INTEGER NOT NULL DEFAULT 0
            )
        """.trimIndent())
        db.execSQL("""
            CREATE TABLE exercices (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                seance_id INTEGER NOT NULL,
                nom TEXT NOT NULL,
                series INTEGER NOT NULL,
                repetitions INTEGER NOT NULL,
                poids_kg REAL,
                FOREIGN KEY (seance_id) REFERENCES seances(id) ON DELETE CASCADE
            )
        """.trimIndent())
    }

    // Appelée quand DATABASE_VERSION augmente
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS exercices")
        db.execSQL("DROP TABLE IF EXISTS seances")
        db.execSQL("DROP TABLE IF EXISTS profil")
        onCreate(db)
    }
    // Nécessaire pour que ON DELETE CASCADE fonctionne sur Android
    override fun onOpen(db: SQLiteDatabase) {
        super.onOpen(db)
        db.execSQL("PRAGMA foreign_keys = ON")
    }
}