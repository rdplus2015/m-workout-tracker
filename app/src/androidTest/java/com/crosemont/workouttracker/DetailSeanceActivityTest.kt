// Code généré à l'aide de Claude (Anthropic)

package com.crosemont.workouttracker

import android.content.Intent
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import com.crosemont.workouttracker.model.Seance
import com.crosemont.workouttracker.model.database.WorkoutRepository
import com.crosemont.workouttracker.view.DetailSeanceActivity
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

// Test E2E — Noémie
// Parcours : ouvrir une séance existante, ajouter un exercice, vérifier qu'il apparaît dans la liste
@RunWith(AndroidJUnit4::class)
class DetailSeanceActivityTest {

    private var seanceId: Long = -1L

    // setUp : insérer une séance en BD avant de lancer l'activité
    @Before
    fun setUp() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val repository = WorkoutRepository(context)
        val seance = Seance(nom = "Séance test", date = "2025-01-20", duree_min = 30)
        seanceId = repository.insererSeance(seance)
    }

    @Test
    fun ajouterUnExerciceEtVerifierAffichage() {
        // Arrange : lancer l'activité manuellement avec le vrai seanceId créé dans setUp
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, DetailSeanceActivity::class.java).apply {
            putExtra("SEANCE_ID", seanceId)
        }

        ActivityScenario.launch<DetailSeanceActivity>(intent).use {

            // Act : afficher le formulaire d'ajout d'exercice
            onView(withId(R.id.btnAfficherFormulaireExercice)).perform(click())

            // Saisir les données de l'exercice
            onView(withId(R.id.editNomExercice)).perform(replaceText("Squat"))
            onView(withId(R.id.editSeries)).perform(replaceText("3"))
            onView(withId(R.id.editRepetitions)).perform(replaceText("10"))
            onView(withId(R.id.editPoidsExercice)).perform(replaceText("80"))

            // Valider l'exercice
            onView(withId(R.id.btnValiderExercice)).perform(click())

            // Assert : l'exercice apparaît dans le RecyclerView
            onView(withText("Squat")).check(matches(isDisplayed()))
        }
    }
}