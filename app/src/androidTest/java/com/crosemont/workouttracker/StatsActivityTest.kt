// Code généré à l'aide de Claude (Anthropic)

package com.crosemont.workouttracker

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.crosemont.workouttracker.view.StatsActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// Test E2E — Lawens
// Parcours : naviguer vers StatsActivity, vérifier les éléments de l'écran
@RunWith(AndroidJUnit4::class)
class StatsActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(StatsActivity::class.java)

    // Test 1 — vérifier que les éléments principaux de l'écran sont affichés
    @Test
    fun verifierAffichageEcranStats() {
        onView(withId(R.id.recyclerStats)).check(matches(isDisplayed()))
        onView(withId(R.id.editFiltreExercice)).check(matches(isDisplayed()))
        onView(withId(R.id.txtTotalSeances)).check(matches(isDisplayed()))
        onView(withId(R.id.txtTotalExercices)).check(matches(isDisplayed()))
    }

    // Test 2 — saisir un filtre et vérifier que le champ contient le texte saisi
    @Test
    fun saisirFiltreEtVerifierChamp() {
        onView(withId(R.id.editFiltreExercice)).perform(replaceText("Squat"))
        onView(withId(R.id.editFiltreExercice)).check(matches(withText("Squat")))
    }
}