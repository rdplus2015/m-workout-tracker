# WorkoutTracker

Application Android native de suivi d'entraînement, développée en Kotlin dans le cadre du cours 420-G25-RO Applications natives 2 — Hiver 2026.

---

## Membres de l'équipe

| Nom | DA | Rôle |
|-----|----|------|
| Otoko Okitasombo, Ridi | 6200167 | Chef de projet · Écran 1 · Base de données · Gestion Git |
| Gil, Noémie | 2124464 | Écran 2 · Interface graphique (XML, thèmes, mode sombre) |
| Ceide, Lawens Dufrens | 2424553 | Écran 3 · Profil · Statistiques |

---

## Description

WorkoutTracker permet de créer des séances d'entraînement, d'y ajouter des exercices, de consulter un profil utilisateur et de visualiser des statistiques de progression. Les données sont stockées localement via SQLite sans dépendance externe. L'application inclut un mode sombre.

L'application suit l'architecture MVP (Modèle-Vue-Présentateur) avec une séparation stricte des responsabilités : aucune logique métier dans les activités.

---

## Fonctionnalités

- Créer, modifier et supprimer des séances d'entraînement
- Ajouter des exercices à une séance (séries, répétitions, poids)
- Sélectionner la date d'une séance via `DatePickerDialog`
- Profil utilisateur : nom, poids en livres, date de naissance avec calcul d'âge automatique, genre (Homme / Femme / Autre)
- Statistiques par exercice : meilleur poids, 1RM (formule d'Epley avec les vraies répétitions), calories estimées (formule MET)
- Filtre de recherche sur les statistiques, sauvegardé entre les sessions via `SharedPreferences`
- Mode sombre via switch dans l'écran profil
- Sauvegarde de l'état des formulaires à la rotation d'écran (`onSaveInstanceState`)

---

## Architecture MVP

```
Vue (Activities + Adapters + Layouts XML)
        ↕  Contrats (interfaces)
Présentateur (Presenters — logique, validations, conversions)
        ↕
Modèle (WorkoutRepository + WorkoutDbHelper + data classes)
```

### Couches

**Modèle**
- `Seance.kt` — données d'une séance
- `DetailSeance.kt` — données d'un exercice
- `Profil.kt` — données du profil utilisateur (constantes `SEXE_HOMME`, `SEXE_FEMME`, `SEXE_AUTRE`)
- `StatistiqueExercice.kt` — données calculées par exercice
- `WorkoutDbHelper.kt` — création et migration de la base de données SQLite (v2)
- `WorkoutRepository.kt` — toutes les opérations CRUD et requêtes (JOIN, GROUP BY, LIKE, ORDER BY)
- `WorkoutSettings.kt` — encapsulation des `SharedPreferences`

**Vue**
- `SeanceActivity.kt` — liste des séances avec recherche en temps réel
- `DetailSeanceActivity.kt` — formulaire séance + liste des exercices
- `ProfilActivity.kt` — profil utilisateur avec avatar et résumé
- `StatsActivity.kt` — statistiques filtrables
- `SeanceAdapter.kt` — adaptateur RecyclerView pour les séances
- `ExerciceAdapter.kt` — adaptateur RecyclerView pour les exercices
- `StatsAdapter.kt` — adaptateur RecyclerView pour les statistiques

**Présentateur**
- `SeancePresenter.kt`
- `DetailSeancePresenter.kt`
- `ProfilPresenter.kt`
- `StatsPresenter.kt`

**Contrats**
- `SeanceContract.kt`
- `DetailSeanceContract.kt`
- `ProfilContract.kt`
- `StatsContract.kt`

---

## Base de données SQLite

Version actuelle : **2**

### Schéma

```
profil
  id INTEGER PK
  nom TEXT
  poids_lbs REAL
  date_naissance TEXT
  sexe TEXT

seances
  id INTEGER PK
  nom TEXT
  date TEXT
  duree_min INTEGER

exercices
  id INTEGER PK
  seance_id INTEGER FK → seances(id) ON DELETE CASCADE
  nom TEXT
  series INTEGER
  repetitions INTEGER
  poids_kg REAL
```

### Migration v1 → v2

- Colonne `age` remplacée par `date_naissance`
- Colonne `poids_kg` remplacée par `poids_lbs` dans la table `profil`

### Requêtes clés

- `LIKE` — recherche de séances par nom
- `ORDER BY date DESC` — tri des séances
- `JOIN + GROUP BY` — calcul des statistiques par exercice
- `COUNT(*)` — totaux pour l'écran statistiques

---

## Installation

1. Cloner le dépôt
2. Ouvrir le projet dans Android Studio (version Electric Eel ou plus récente)
3. Laisser Gradle synchroniser les dépendances
4. Lancer l'application sur un émulateur ou appareil physique **(API 24+)**

---

## Exécution des tests

### Tests unitaires (sans émulateur)

```bash
./gradlew test
```

Ou dans Android Studio : clic droit sur le dossier `test/` → Run

Fichiers :
- `SeancePresenterTest.kt`
- `DetailSeancePresenterTest.kt`
- `ProfilPresenterTest.kt`
- `StatsPresenterTest.kt`

### Tests bout-en-bout Espresso (émulateur requis)

```bash
./gradlew connectedAndroidTest
```

Ou dans Android Studio : clic droit sur le dossier `androidTest/` → Run

Fichiers :
- `SeanceActivityTest.kt` — créer une séance et vérifier l'affichage
- `DetailSeanceActivityTest.kt` — ajouter un exercice et vérifier le RecyclerView
- `StatsActivityTest.kt` — vérifier le calcul 1RM dans les statistiques
- `ProfilActivityTest.kt` — saisir un profil et vérifier le résumé

---

## Technologies utilisées

- Kotlin
- Android SDK (API 24+)
- Architecture MVP avec contrats (interfaces)
- SQLite via `SQLiteOpenHelper` (sans ORM)
- RecyclerView + Adapter + ViewHolder
- SharedPreferences
- DatePickerDialog
- JUnit 4 + Mockito (tests unitaires)
- Espresso (tests bout-en-bout)

---

## Répartition des tâches

| Tâche | Responsable principal | Support |
|-------|-----------------------|---------|
| Setup projet + structure MVP | Ridi | Tous |
| Data classes Kotlin | Ridi | Tous |
| Contrats MVP (interfaces) | Ridi | Tous |
| Base de données SQLite (`WorkoutDbHelper`, `WorkoutRepository`) | Ridi | — |
| `SeancePresenter` + tests unitaires | Ridi | — |
| `SeanceActivity` — Écran 1 | Ridi | — |
| Gestion Git (branches, merges, revues de code) | Ridi | — |
| Test E2E `SeanceActivityTest` | Ridi | — |
| `DetailSeancePresenter` + tests unitaires | Noémie | — |
| `DetailSeanceActivity` — Écran 2 | Noémie | — |
| Interface graphique (XML, styles, thèmes, couleurs) | Noémie | — |
| Mode sombre | Noémie | — |
| `onSaveInstanceState` (rotation d'écran) | Noémie | — |
| Test E2E `DetailSeanceActivityTest` | Noémie | — |
| `ProfilPresenter` + tests unitaires | Lawens | — |
| `StatsPresenter` + tests unitaires | Lawens | — |
| `ProfilActivity` — Écran 3a | Lawens | — |
| `StatsActivity` — Écran 3b | Lawens | — |
| `WorkoutSettings` (SharedPreferences) | Lawens | — |
| Test E2E `StatsActivityTest` | Lawens | — |
| Test E2E `ProfilActivityTest` | Lawens | — |
| `README.md` + `rapport_iag.md` | Noémie | — |

---

## Gestion de version Git

- Branche `main` protégée — aucun commit direct
- Branches `feature/*` par tâche pour chaque membre
- Merge requests obligatoires avec revue de code avant chaque fusion
- Ridi : chef de projet, responsable des merges
- Noémie + Lawens : revieweurs sur chaque MR
- Tag `v1.0` à la remise finale
