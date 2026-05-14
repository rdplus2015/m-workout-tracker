// ============================================================
// GÉNÉRÉ AVEC ASSISTANCE IA — GitHub Copilot / Claude
// Révisé et validé par : Noémie Gil
// ============================================================

package com.crosemont.workouttracker.presenter

import com.crosemont.workouttracker.contract.DetailSeanceContract
import com.crosemont.workouttracker.model.DetailSeance
import com.crosemont.workouttracker.model.Seance
import com.crosemont.workouttracker.model.database.WorkoutRepository
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.any
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

// Tests unitaires du DetailSeancePresenter
@RunWith(MockitoJUnitRunner::class)
class DetailSeancePresenterTest {

    // Fausse vue : Mockito l'implémente automatiquement via le contrat
    @Mock
    lateinit var mockVue: DetailSeanceContract.View

    // Faux repository : pas de vraie BD pendant les tests
    @Mock
    lateinit var mockRepository: WorkoutRepository

    // Le vprésentateur qu'on teste:  construit manuellement dans @Before
    private lateinit var presenter: DetailSeancePresenter

    @Before
    fun setUp() {
        presenter = DetailSeancePresenter(mockVue, mockRepository)
    }

    // Test 1 — nom vide : erreur affichée, écran jamais fermé
    // verify(never()) = vérifie qu'une méthode n'a PAS été appelée
    @Test
    fun `sauvegarderSeance avec nom vide appelle afficherErreur et non fermerEcran`() {
        presenter.sauvegarderSeance(nom = "", date = "2026-04-30", duree = 60)
        verify(mockVue).afficherErreur(any())
        verify(mockVue, never()).fermerEcran()
    }

    // Test 2 — exercice sans nom : erreur affichée
    @Test
    fun `ajouterExercice avec nom vide appelle afficherErreur`() {
        presenter.ajouterExercice(nom = "", series = 3, reps = 10, poids = null)
        verify(mockVue).afficherErreur(any())
    }

    // Test 3 — séance valide : insertée dans le repository et écran fermé
    @Test
    fun `sauvegarderSeance valide insere la seance et ferme l ecran`() {
        presenter.sauvegarderSeance(nom = "Jambes", date = "2026-04-30", duree = 60)
        verify(mockRepository).insererSeance(any())
        verify(mockVue).fermerEcran()
    }

    // Test 4 — id invalide : return silencieux, afficherSeance jamais appelé
    // Le présentateur ne peut pas afficherErreur ici car SeanceIntrouvable
    // n'existe pas dans DetailSeanceContract.MessageErreur
    @Test
    fun `chargerSeance avec id invalide n appelle pas afficherSeance`() {
        whenever(mockRepository.obtenirSeanceParId(99L)).thenReturn(null)
        presenter.chargerSeance(99L)
        verify(mockVue, never()).afficherSeance(any())
        verify(mockVue, never()).afficherExercices(any())
    }

    // Test 5 — id valide : afficherSeance et afficherExercices appelés
    @Test
    fun `chargerSeance valide appelle afficherSeance et afficherExercices`() {
        val seance = Seance(id = 1L, nom = "Jambes", date = "2026-04-30", duree_min = 60)
        whenever(mockRepository.obtenirSeanceParId(1L)).thenReturn(seance)
        whenever(mockRepository.obtenirExercicesDeSeance(1L)).thenReturn(listOf())
        presenter.chargerSeance(1L)
        verify(mockVue).afficherSeance(seance)
        verify(mockVue).afficherExercices(any())
    }
}