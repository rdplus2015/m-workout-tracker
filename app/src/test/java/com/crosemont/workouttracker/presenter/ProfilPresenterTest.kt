package com.crosemont.workouttracker.presenter

import com.crosemont.workouttracker.contract.ProfilContract
import com.crosemont.workouttracker.model.Profil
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

// Tests unitaires du ProfilPresenter — tourne sur JVM locale, sans émulateur
// Couche : Présentateur (MVP) — Lawens
@RunWith(MockitoJUnitRunner::class)
class ProfilPresenterTest {

    // Fausse vue — Mockito l'implémente via le contrat
    @Mock
    lateinit var mockVue: ProfilContract.View

    // Faux repository — pas de vraie BD pendant les tests
    @Mock
    lateinit var mockRepository: WorkoutRepository

    // Le VRAI présentateur qu'on teste
    private lateinit var presenter: ProfilPresenter

    @Before
    fun setUp() {
        presenter = ProfilPresenter(mockVue, mockRepository)
    }

    // Test 1 — poids = 0.0 → erreur affichée, repository jamais appelé
    @Test
    fun `sauvegarderProfil avec poids zero appelle afficherErreur et non repository`() {
        presenter.sauvegarderProfil(nom = "Ridi", poids = 0.0, age = 25, sexe = "H")
        verify(mockVue).afficherErreur(any())
        verify(mockRepository, never()).insererOuMettreAJourProfil(any())
    }

    // Test 2 — age = 0 → erreur affichée, repository jamais appelé
    @Test
    fun `sauvegarderProfil avec age zero appelle afficherErreur`() {
        presenter.sauvegarderProfil(nom = "Ridi", poids = 75.0, age = 0, sexe = "H")
        verify(mockVue).afficherErreur(any())
        verify(mockRepository, never()).insererOuMettreAJourProfil(any())
    }

    // Test 3 — profil valide → sauvegardé et affiché
    @Test
    fun `sauvegarderProfil valide sauvegarde et affiche le profil`() {
        presenter.sauvegarderProfil(nom = "Ridi", poids = 75.0, age = 25, sexe = "H")
        verify(mockRepository).insererOuMettreAJourProfil(any())
        verify(mockVue).afficherProfil(any())
    }

    // Test 4 — aucun profil en BD → affiche un profil vide par défaut
    @Test
    fun `chargerProfil sans profil existant affiche profil vide`() {
        whenever(mockRepository.obtenirProfil()).thenReturn(null)
        presenter.chargerProfil()
        verify(mockVue).afficherProfil(any())
    }
}