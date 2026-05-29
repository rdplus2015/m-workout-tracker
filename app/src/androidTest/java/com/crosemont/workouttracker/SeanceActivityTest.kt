// Code généré à l'aide de Claude (Anthropic)

package com.crosemont.workouttracker

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.crosemont.workouttracker.view.SeanceActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// Test E2E — Ridi
// Parcours : créer une séance et vérifier qu'elle apparaît dans la liste
@RunWith(AndroidJUnit4::class)
class SeanceActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(SeanceActivity::class.java)

    @Test
    fun creerEtAfficherUneSeance() {
        // Arrange : l'activité est lancée automatiquement par la règle

        // Act : cliquer sur le FAB pour ouvrir DetailSeanceActivity
        onView(withId(R.id.fabAjouter)).perform(click())

        // Saisir le nom de la séance
        onView(withId(R.id.editNomSeance)).perform(replaceText("Jambes lundi"))

        // Saisir une date valide
        onView(withId(R.id.editDateSeance)).perform(replaceText("2025-01-20"))

        // Saisir une durée
        onView(withId(R.id.editDureeSeance)).perform(replaceText("45"))

        // Sauvegarder la séance
        onView(withId(R.id.btnSauvegarderSeance)).perform(click())

        // Assert : la séance apparaît dans la liste de SeanceActivity
        onView(withText("Jambes lundi")).check(matches(isDisplayed()))
    }
}