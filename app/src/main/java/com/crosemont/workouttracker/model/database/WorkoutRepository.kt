// Important : certaines fonctions ont été développées avec l'aide de l'intelligence artificielle Claude (Anthropic)

package com.crosemont.workouttracker.model.database

import android.content.ContentValues
import android.content.Context
import com.crosemont.workouttracker.model.DetailSeance
import com.crosemont.workouttracker.model.Profil
import com.crosemont.workouttracker.model.Seance
import android.database.sqlite.SQLiteDatabase

// Point d'accès unique à la base de données
class WorkoutRepository(context: Context) {

    private val helper = WorkoutDbHelper(context)

    // SÉANCES

    fun insererSeance(seance: Seance): Long {
        val values = ContentValues().apply {
            put("nom", seance.nom)
            put("date", seance.date)
            put("duree_min", seance.duree_min)
        }
        return helper.writableDatabase.insert("seances", null, values)
    }

    fun obtenirToutesSeances(): List<Seance> {
        val seances = mutableListOf<Seance>()
        val cursor = helper.readableDatabase.query(
            "seances", null, null, null, null, null, "date DESC"
        )
        cursor.use {
            while (it.moveToNext()) {
                seances.add(
                    Seance(
                        id = it.getLong(it.getColumnIndexOrThrow("id")),
                        nom = it.getString(it.getColumnIndexOrThrow("nom")),
                        date = it.getString(it.getColumnIndexOrThrow("date")),
                        duree_min = it.getInt(it.getColumnIndexOrThrow("duree_min"))
                    )
                )
            }
        }
        return seances
    }

    fun obtenirSeanceParId(id: Long): Seance? {
        val cursor = helper.readableDatabase.query(
            "seances", null, "id = ?", arrayOf(id.toString()), null, null, null
        )
        return cursor.use {
            if (it.moveToFirst()) Seance(
                id = it.getLong(it.getColumnIndexOrThrow("id")),
                nom = it.getString(it.getColumnIndexOrThrow("nom")),
                date = it.getString(it.getColumnIndexOrThrow("date")),
                duree_min = it.getInt(it.getColumnIndexOrThrow("duree_min"))
            ) else null
        }
    }

    fun mettreAJourSeance(seance: Seance): Boolean {
        val values = ContentValues().apply {
            put("nom", seance.nom)
            put("date", seance.date)
            put("duree_min", seance.duree_min)
        }
        return helper.writableDatabase.update(
            "seances", values, "id = ?", arrayOf(seance.id.toString())
        ) > 0
    }

    fun supprimerSeance(id: Long): Boolean {
        return helper.writableDatabase.delete(
            "seances", "id = ?", arrayOf(id.toString())
        ) > 0
    }

    fun rechercherSeances(nom: String): List<Seance> {
        val seances = mutableListOf<Seance>()
        val cursor = helper.readableDatabase.query(
            "seances", null, "nom LIKE ?", arrayOf("%$nom%"), null, null, "date DESC"
        )
        cursor.use {
            while (it.moveToNext()) {
                seances.add(
                    Seance(
                        id = it.getLong(it.getColumnIndexOrThrow("id")),
                        nom = it.getString(it.getColumnIndexOrThrow("nom")),
                        date = it.getString(it.getColumnIndexOrThrow("date")),
                        duree_min = it.getInt(it.getColumnIndexOrThrow("duree_min"))
                    )
                )
            }
        }
        return seances
    }

    // EXERCICES

    fun insererExercice(detailSeance: DetailSeance): Long {
        val values = ContentValues().apply {
            put("seance_id", detailSeance.seance_id)
            put("nom", detailSeance.nom)
            put("series", detailSeance.series)
            put("repetitions", detailSeance.repetitions)
            put("poids_kg", detailSeance.poids_kg)
        }
        return helper.writableDatabase.insert("exercices", null, values)
    }

    fun obtenirExercicesDeSeance(seanceId: Long): List<DetailSeance> {
        val detailSeances = mutableListOf<DetailSeance>()
        val cursor = helper.readableDatabase.query(
            "exercices", null, "seance_id = ?", arrayOf(seanceId.toString()), null, null, null
        )
        cursor.use {
            while (it.moveToNext()) {
                detailSeances.add(
                    DetailSeance(
                        id = it.getLong(it.getColumnIndexOrThrow("id")),
                        seance_id = it.getLong(it.getColumnIndexOrThrow("seance_id")),
                        nom = it.getString(it.getColumnIndexOrThrow("nom")),
                        series = it.getInt(it.getColumnIndexOrThrow("series")),
                        repetitions = it.getInt(it.getColumnIndexOrThrow("repetitions")),
                        poids_kg = if (it.isNull(it.getColumnIndexOrThrow("poids_kg"))) null
                        else it.getDouble(it.getColumnIndexOrThrow("poids_kg"))
                    )
                )
            }
        }
        return detailSeances
    }

    fun mettreAJourExercice(detailSeance: DetailSeance): Boolean {
        val values = ContentValues().apply {
            put("nom", detailSeance.nom)
            put("series", detailSeance.series)
            put("repetitions", detailSeance.repetitions)
            put("poids_kg", detailSeance.poids_kg)
        }
        return helper.writableDatabase.update(
            "exercices", values, "id = ?", arrayOf(detailSeance.id.toString())
        ) > 0
    }

    fun supprimerExercice(id: Long): Boolean {
        return helper.writableDatabase.delete(
            "exercices", "id = ?", arrayOf(id.toString())
        ) > 0
    }

    // PROFIL

    fun insererOuMettreAJourProfil(profil: Profil) {
        val values = ContentValues().apply {
            put("id", 1)
            put("nom", profil.nom)
            put("poids_kg", profil.poids_kg)
            put("date_naissance", profil.dateNaissance)
            put("sexe", profil.sexe)
        }
        helper.writableDatabase.insertWithOnConflict(
            "profil", null, values, SQLiteDatabase.CONFLICT_REPLACE
        )
    }

    fun obtenirProfil(): Profil? {
        val cursor = helper.readableDatabase.query(
            "profil", null, null, null, null, null, null
        )
        return cursor.use {
            if (it.moveToFirst()) Profil(
                id = it.getLong(it.getColumnIndexOrThrow("id")),
                nom = it.getString(it.getColumnIndexOrThrow("nom")),
                poids_kg = it.getDouble(it.getColumnIndexOrThrow("poids_kg")),
                dateNaissance = it.getString(it.getColumnIndexOrThrow("date_naissance")),
                sexe = it.getString(it.getColumnIndexOrThrow("sexe"))
            ) else null
        }
    }

    //STATISTIQUES

    // Retourne le meilleur poids par exercice - SELECT nom, MAX(poids_kg) GROUP BY nom
    fun getMeilleursPoidsParExercice(): Map<String, Double> {
        val resultats = mutableMapOf<String, Double>()
        val cursor = helper.readableDatabase.rawQuery(
            "SELECT nom, MAX(poids_kg) as max_poids FROM exercices GROUP BY nom", null
        )
        cursor.use {
            while (it.moveToNext()) {
                val nom = it.getString(it.getColumnIndexOrThrow("nom"))
                val poids = it.getDouble(it.getColumnIndexOrThrow("max_poids"))
                resultats[nom] = poids
            }
        }
        return resultats
    }

    // Retourne les calories brûlées par exercice via jointure exercices X profil
    // Formule : MET X poids(kg) X durée(h) -  approximation simple avec MET = 5.0
    // rawQuery obligatoire ici car JOIN n'est pas supporté par la méthode query()
    fun getCaloriesParExercice(): Map<String, Double> {
        val resultats = mutableMapOf<String, Double>()
        val cursor = helper.readableDatabase.rawQuery(
            """
        SELECT e.nom, 
               (MAX(e.poids_kg) * 0.1 * p.poids_kg / p.age) as calories
        FROM exercices e
        JOIN profil p ON p.id = 1
        GROUP BY e.nom
        """.trimIndent(),
            null
        )
        cursor.use {
            while (it.moveToNext()) {
                val nom = it.getString(it.getColumnIndexOrThrow("nom"))
                val calories = it.getDouble(it.getColumnIndexOrThrow("calories"))
                resultats[nom] = calories
            }
        }
        return resultats
    }

    fun compterSeances(): Int {
        val cursor = helper.readableDatabase.rawQuery(
            "SELECT COUNT(*) FROM seances", null
        )
        return cursor.use {
            if (it.moveToFirst()) it.getInt(0) else 0
        }
    }
}