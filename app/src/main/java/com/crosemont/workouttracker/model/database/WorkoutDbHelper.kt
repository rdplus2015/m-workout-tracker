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
        // Version 2 : age -> date_naissance, poids_kg -> poids_lbs
        const val DATABASE_VERSION = 2
    }

    // Appelée UNE SEULE FOIS au premier lancement
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE profil (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nom TEXT NOT NULL,
                poids_lbs REAL NOT NULL,
                date_naissance TEXT NOT NULL,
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
        if (oldVersion < 2) {
            // Migration : age -> date_naissance, poids_kg -> poids_lbs dans la table profil
            db.execSQL("ALTER TABLE profil ADD COLUMN date_naissance TEXT NOT NULL DEFAULT ''")
            db.execSQL("ALTER TABLE profil ADD COLUMN poids_lbs REAL NOT NULL DEFAULT 0.0")
            db.execSQL("ALTER TABLE profil DROP COLUMN age")
            db.execSQL("ALTER TABLE profil DROP COLUMN poids_kg")
        }
    }

    // Nécessaire pour que ON DELETE CASCADE fonctionne sur Android
    override fun onOpen(db: SQLiteDatabase) {
        super.onOpen(db)
        db.execSQL("PRAGMA foreign_keys = ON")
    }
}