package com.crosemont.workouttracker

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.crosemont.workouttracker.model.DetailSeance
import com.crosemont.workouttracker.model.Seance
import com.crosemont.workouttracker.model.database.WorkoutRepository
import com.crosemont.workouttracker.view.StatsActivity
import org.hamcrest.Matchers.containsString
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// Test E2E — Lawens
// Parcours : créer une séance avec un exercice Squat 80kg 10 reps, naviguer vers StatsActivity,
// vérifier que le 1RM calculé (~106) s'affiche bien
// Formule Epley : 80 x (1 + 10/30.0) = 80 x 1.333 = 106.67 -> affichage contient "106"
@RunWith(AndroidJUnit4::class)
class StatsActivityTest {

    // setUp : insérer une séance avec un exercice Squat en BD
    @Before
    fun setUp() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val repository = WorkoutRepository(context)
        val seanceId = repository.insererSeance(
            Seance(nom = "Séance stats test", date = "2025-01-20", duree_min = 60)
        )
        repository.insererExercice(
            DetailSeance(
                seance_id = seanceId,
                nom = "Squat",
                series = 3,
                repetitions = 10,
                poids_kg = 80.0
            )
        )
    }

    @get:Rule
    val activityRule = ActivityScenarioRule(StatsActivity::class.java)

    @Test
    fun verifierAffichageUnRM() {
        // Assert : le RecyclerView est visible
        onView(withId(R.id.recyclerStats)).check(matches(isDisplayed()))

        // Assert : un TextView contenant "106" est affiché dans la liste
        // containsString est de Hamcrest — vérifie une sous-chaîne dans un TextView
        onView(withText(containsString("106"))).check(matches(isDisplayed()))
    }
}