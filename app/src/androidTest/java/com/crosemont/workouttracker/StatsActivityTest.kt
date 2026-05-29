package com.crosemont.workouttracker

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.hasMinimumChildCount
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.crosemont.workouttracker.model.DetailSeance
import com.crosemont.workouttracker.model.Seance
import com.crosemont.workouttracker.model.database.WorkoutRepository
import com.crosemont.workouttracker.view.StatsActivity
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// Test E2E — Lawens
// Parcours : créer une séance avec un exercice Squat 80kg 10 reps, naviguer vers StatsActivity,
// vérifier que le RecyclerView des stats affiche au moins un résultat
@RunWith(AndroidJUnit4::class)
class StatsActivityTest {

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
        // Assert : le RecyclerView des stats est visible
        onView(withId(R.id.recyclerStats)).check(matches(isDisplayed()))

        // Assert : le RecyclerView contient au moins un item (Squat inséré en setUp)
        onView(withId(R.id.recyclerStats)).check(matches(hasMinimumChildCount(1)))
    }
}