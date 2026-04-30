# WorkoutTracker

Application mobile Android native de suivi d'entraînement, développée en Kotlin avec une base de données SQLite et l'architecture MVP.

## Membres de l'équipe

| Nom | DA | Responsabilité principale |
|---|---|---|
| Otoko Okitasombo, Ridi | 6200167 | Écran 1 (Liste des séances) + Base de données |
| Gil, Noémie | 2124464 | Écran 2 (Détail d'une séance) |
| Ceide, Lawens Dufrens | 2424553 | Écran 3 (Profil utilisateur + Statistiques) |

## Technologies utilisées

- Kotlin
- Android SDK (API 24+)
- SQLite
- Architecture MVP (Modèle-Vue-Présentateur)
- JUnit + Mockito (tests unitaires)
- Espresso (tests bout-en-bout)

## Installation

1. Cloner le dépôt :
```bash
git clone https://git.dti.crosemont.quebec/6200167/workouttracker.git
```
2. Ouvrir le projet dans Android Studio
3. Lancer sur un émulateur API 24+

## Architecture

Le projet suit l'architecture **MVP** avec une séparation claire des responsabilités :

- `model/` - Données et logique métier (data classes + accès base de données)
- `contract/` - Interfaces définissant la communication entre les couches
- `presenter/` - Orchestre la logique entre la Vue et le Modèle
- `view/` - Activités Android (affichage uniquement)

## Cours

420-G25-RO - Applications natives 2 - Hiver 2026 - Keven Chaussé