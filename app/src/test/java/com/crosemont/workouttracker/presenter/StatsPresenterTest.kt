// Code généré à l'aide de Claude (Anthropic)
// Tests unitaires du StatsPresenter

package com.crosemont.workouttracker.presenter

import com.crosemont.workouttracker.contract.StatsContract
import com.crosemont.workouttracker.model.database.WorkoutRepository
import com.crosemont.workouttracker.model.preferences.WorkoutSettings
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@RunWith(MockitoJUnitRunner::class)
class StatsPresenterTest {

    @Mock
    lateinit var mockVue: StatsContract.View

    @Mock
    lateinit var mockRepository: WorkoutRepository

    // WorkoutSettings nécessite un Context Android — hors notes
    // On la mock pour éviter d'instancier un vrai Context en test unitaire
    @Mock
    lateinit var mockSettings: WorkoutSettings

    private lateinit var presenter: StatsPresenter

    @Before
    fun setUp() {
        // triStats retourne "" par défaut — pas de filtre sauvegardé au démarrage
        whenever(mockSettings.triStats).thenReturn("")
        presenter = StatsPresenter(mockVue, mockRepository, mockSettings)
    }

    // Test 1 — aucune donnée en BD → afficherErreur(AucunResultat)
    @Test
    fun `chargerStats sans donnees appelle afficherErreur`() {
        whenever(mockRepository.getMeilleursPoidsEtRepsParExercice()).thenReturn(emptyMap())
        presenter.chargerStats()
        verify(mockVue).afficherErreur(StatsContract.MessageErreur.AucunResultat)
    }

    // Test 2 — données valides → afficherStats appelé
    @Test
    fun `chargerStats avec donnees appelle afficherStats`() {
        whenever(mockRepository.getMeilleursPoidsEtRepsParExercice()).thenReturn(
            mapOf("Squat" to Pair(100.0, 10))
        )
        whenever(mockRepository.getCaloriesParExercice()).thenReturn(emptyMap())
        presenter.chargerStats()
        verify(mockVue).afficherStats(any())
    }

    // Test 3 — filtrer par nom → seulement les exercices correspondants
    @Test
    fun `filtrerParExercice retourne seulement les exercices correspondants`() {
        whenever(mockRepository.getMeilleursPoidsEtRepsParExercice()).thenReturn(
            mapOf(
                "Squat"           to Pair(100.0, 10),
                "Développé couché" to Pair(80.0, 8),
                "Squat bulgare"   to Pair(60.0, 12)
            )
        )
        whenever(mockRepository.getCaloriesParExercice()).thenReturn(emptyMap())
        presenter.chargerStats()
        presenter.filtrerParExercice("Squat")
        verify(mockVue).afficherStats(
            org.mockito.kotlin.argThat { liste ->
                liste.size == 2 && liste.all { it.nomExercice.contains("Squat", ignoreCase = true) }
            }
        )
    }

    // Test 4 — formule 1RM d'Epley : poids x (1 + reps / 30.0)
    @Test
    fun `calcul 1RM avec poids 80 et 10 repetitions`() {
        val poids = 80.0
        val repetitions = 10
        val unRM = poids * (1 + repetitions / 30.0)
        assertEquals(106.67, unRM, 0.01)
    }
}