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
import com.crosemont.workouttracker.view.ProfilActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// Test E2E — Lawens
// Parcours : saisir un profil complet, sauvegarder, vérifier que le nom apparaît dans le résumé
@RunWith(AndroidJUnit4::class)
class ProfilActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(ProfilActivity::class.java)

    @Test
    fun saisirProfilEtVerifierAffichageNom() {
        // Arrange : l'activité est lancée automatiquement par la règle

        // Act : saisir le nom
        onView(withId(R.id.editNom)).perform(replaceText("Lawens"))

        // Saisir le poids
        onView(withId(R.id.editPoids)).perform(replaceText("180"))

        // Saisir la date de naissance directement (le champ accepte le texte en mode test)
        onView(withId(R.id.editDateNaissance)).perform(replaceText("2000-05-15"))

        // Sélectionner le sexe Homme
        onView(withId(R.id.radioHomme)).perform(click())

        // Sauvegarder le profil
        onView(withId(R.id.btnSauvegarderProfil)).perform(click())

        // Assert : le nom apparaît dans le résumé de l'avatar
        onView(withText("Lawens")).check(matches(isDisplayed()))
    }
}