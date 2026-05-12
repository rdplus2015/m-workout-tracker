// Code généré à l'aide de Claude (Anthropic)
// Description : Tests unitaires JUnit4 avec Mockito — mock de la Vue et du Repository,
// patron whenever/verify (Arrange/Act/Assert) pour chargerSeances, supprimerSeance et rechercherSeance

package com.crosemont.workouttracker.presenter

import com.crosemont.workouttracker.contract.SeanceContract
import com.crosemont.workouttracker.model.Seance
import com.crosemont.workouttracker.model.database.WorkoutRepository
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.junit.runner.RunWith

// Tests unitaires du SeancePresenter — tourne sur JVM locale, sans émulateur
// Couche : Présentateur (MVP) — Ridi
@RunWith(MockitoJUnitRunner::class)
class SeancePresenterTest {

    @Mock
    lateinit var mockVue: SeanceContract.View

    @Mock
    lateinit var mockRepository: WorkoutRepository

    private lateinit var presenter: SeancePresenter

    @Before
    fun setUp() {
        presenter = SeancePresenter(mockVue, mockRepository)
    }

    // Test 1 — chargerSeances() appelle vue.afficherSeances()
    @Test
    fun `chargerSeances appelle afficherSeances avec la liste`() {
        whenever(mockRepository.obtenirToutesSeances()).thenReturn(listOf())
        presenter.chargerSeances()
        verify(mockVue).afficherSeances(any())
    }

    // Test 2 — rechercherSeance avec texte vide retourne toutes les séances
    @Test
    fun `rechercherSeance avec texte vide retourne toutes les seances`() {
        val toutesLesSeances = listOf(
            Seance(id = 1, nom = "Jambes", date = "2026-04-01", duree_min = 60)
        )
        whenever(mockRepository.obtenirToutesSeances()).thenReturn(toutesLesSeances)
        presenter.rechercherSeance("")
        verify(mockVue).afficherSeances(toutesLesSeances)
    }

    // Test 3 — supprimerSeance appelle repository avec le bon id
    @Test
    fun `supprimerSeance appelle repository avec le bon id`() {
        whenever(mockRepository.obtenirToutesSeances()).thenReturn(listOf())
        presenter.supprimerSeance(42L)
        verify(mockRepository).supprimerSeance(42L)
    }
}