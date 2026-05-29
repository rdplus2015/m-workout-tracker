# Rapport d'utilisation de l'intelligence artificielle générative

**Projet** : WorkoutTracker — Suivi d'entraînement  
**Cours** : 420-G25-RO Applications natives 2 — Hiver 2026  
**Enseignant** : Keven Chaussé  
**Équipe** : Ridi, Noémie, Lawens

---

## 1. Outils d'IAg utilisés

| Membre | Outil | Utilisation |
|--------|-------|-------------|
| Ridi | Claude (Sonnet 4.6) — claude.ai | Architecture, BD, tests, correction de bugs |
| Noémie | Claude (Sonnet 4.6) — claude.ai · GitHub Copilot (Gemini) | Layouts XML, thèmes, tests |
| Lawens | Claude (Sonnet 4.6) — claude.ai · GitHub Copilot (Gemini) | Presenters, statistiques, tests |

---

## 2. Requêtes formulées pour obtenir de l'aide

### 2.1 Architecture MVP — presenters

- Correction des violations MVP : retrait de la logique des activités (`toIntOrNull`, `toDoubleOrNull`, `when` sur RadioGroup) vers les Presenters
- Correction de la déclaration des presenters avec le type de l'interface plutôt que le type concret

### 2.2 Base de données SQLite

- Génération du schéma initial (`WorkoutDbHelper`) avec les tables `profil`, `seances`, `exercices`
- Migration de la version 1 à 2 : remplacement de la colonne `age` par `date_naissance` et `poids_kg` par `poids_lbs` via `onUpgrade`
- Requêtes `rawQuery` avec `JOIN` et `GROUP BY` pour les statistiques
- Nouvelle requête `getMeilleursPoidsEtRepsParExercice()` retournant `Map<String, Pair<Double, Int>>` pour la formule 1RM avec les vraies répétitions

### 2.3 Calculs statistiques

- Correction de la formule calories : remplacement d'une formule incorrecte par la formule MET (`5.0 × poids_kg × durée_h`) avec conversion lbs vers kg
- Correction de la formule 1RM d'Epley : utilisation des vraies répétitions depuis la BD au lieu d'une valeur fixe de 10

### 2.4 Fonctionnalités

- `DatePickerDialog` dans `ProfilActivity` : clic sur le champ date ouvre un sélecteur au lieu du clavier
- Calcul d'âge automatique à partir de la date de naissance avec `Calendar.getInstance()` (compatible API 24 sans `java.time`)
- Correction du filtre stats : `WorkoutSettings.triStats` avec valeur par défaut `""` au lieu de `"nom"` pour éviter un filtrage parasite au premier lancement
- Genre "Autre" dans le profil : ajout du `RadioButton`, constante `Profil.SEXE_AUTRE`, mise à jour du presenter

### 2.5 Tests

- Génération des tests unitaires avec JUnit 4 et Mockito pour les 4 Presenters (`SeancePresenterTest`, `DetailSeancePresenterTest`, `ProfilPresenterTest`, `StatsPresenterTest`)
- Génération des tests bout-en-bout avec Espresso (`SeanceActivityTest`, `DetailSeanceActivityTest`, `StatsActivityTest`, `ProfilActivityTest`)
- Correction des tests après les changements de signatures des contrats MVP

### 2.6 Documentation

- Génération de `README.md` et du présent rapport (`rapport_iag.md`)

---

## 3. Ajustements et itérations nécessaires

- **Compatibilité API 24** : La première version de la validation de date utilisait `java.time.LocalDate` (API 26+). Remplacé par un regex `^\d{4}-\d{2}-\d{2}$` compatible API 24. Le code API 26 est conservé en commentaire avec explication dans `ProfilPresenter`.
- **Signatures contrats** : Après le passage des conversions (`toIntOrNull`, `toDoubleOrNull`) vers les Presenters, les signatures de `sauvegarderSeance` et `ajouterExercice` ont changé de types numériques vers `String`. Les tests unitaires existants ont dû être mis à jour en conséquence.
- **Import presenter concret dans les activités** : Les activités importaient les classes concrètes des Presenters. Ces imports ont été retirés pour ne dépendre que des interfaces du contrat.
- **StatsContract manquant** : Lors de l'intégration du `StatsPresenter`, le `StatsContract` correspondant n'avait pas été intégré en même temps, causant une erreur de compilation. Les deux fichiers doivent toujours être intégrés ensemble.
- **Accolade manquante dans StatsActivity** : Un patch a accidentellement supprimé la déclaration `override fun afficherErreur(...)`. Corrigé en ré-ajoutant la méthode complète.

---

## 4. Démarches effectuées pour comprendre le code généré

- Lecture et validation de chaque fichier généré avant intégration dans Android Studio
- Vérification que les principes MVP des notes de cours (Semaines 6, 7) sont respectés : aucune logique dans la Vue, Presenter sans dépendance Android
- Test manuel de chaque fonctionnalité sur émulateur après intégration
- Exécution des tests unitaires et Espresso pour valider le comportement réel
- Identification et signalement des éléments hors notes de cours (`java.time`, `withSubstring`, `Regex`)

---

## 5. Fichiers contenant du code généré avec l'IAg

| Fichier | Partie générée |
|---------|----------------|
| `WorkoutDbHelper.kt` | Schéma SQL, migrations `onUpgrade` |
| `WorkoutRepository.kt` | Requêtes `rawQuery` avec JOIN et GROUP BY, formule MET |
| `SeancePresenter.kt` | Logique de chargement, recherche, suppression |
| `DetailSeancePresenter.kt` | Conversions strings brutes, validations |
| `ProfilPresenter.kt` | Validation regex date, calcul sexe via IDs, poids lbs |
| `StatsPresenter.kt` | Formule 1RM d'Epley, filtre sauvegardé, formule MET |
| `ProfilActivity.kt` | DatePickerDialog, calcul d'âge, résumé avatar |
| `StatsActivity.kt` | Implémentation `afficherFiltre`, imports corrects |
| `SeancePresenterTest.kt` | Tests unitaires JUnit + Mockito |
| `DetailSeancePresenterTest.kt` | Tests unitaires JUnit + Mockito |
| `ProfilPresenterTest.kt` | Tests unitaires JUnit + Mockito |
| `StatsPresenterTest.kt` | Tests unitaires JUnit + Mockito |
| `SeanceActivityTest.kt` | Test bout-en-bout Espresso |
| `DetailSeanceActivityTest.kt` | Test bout-en-bout Espresso |
| `StatsActivityTest.kt` | Test bout-en-bout Espresso |
| `ProfilActivityTest.kt` | Test bout-en-bout Espresso |
| `README.md` | Intégralité du fichier |
| `rapport_iag.md` | Intégralité du fichier |

De façon générale, l'IAg a généré tous les fichiers XML de layout (`activity_seance.xml`, `activity_detail_seance.xml`, `activity_profil.xml`, `activity_stats.xml`, `item_seance.xml`, `item_exercice.xml`, `item_stat.xml`) ainsi que `strings.xml`, `colors.xml` et `themes.xml`.

---

## 6. Modifications apportées au code généré

| Fichier | Modification | Raison |
|---------|--------------|--------|
| `ProfilPresenter.kt` | Remplacement de `java.time.LocalDate` par un regex | Compatibilité API 24 (minSdk du projet) |
| `StatsPresenterTest.kt` | Ajout de `whenever(mockSettings.triStats).thenReturn("")` | Sans le mock, `triStats` retourne `null` et `isNotBlank()` plante |
| `DetailSeancePresenterTest.kt` | Mise à jour des signatures `sauvegarderSeance` et `ajouterExercice` | Changement de signatures du contrat (strings brutes) |
| `ProfilPresenterTest.kt` | Remplacement de `age = 0` par `dateNaissanceTexte = "date-invalide"` | Suppression du champ `age`, remplacé par `dateNaissance` |
| `StatsActivity.kt` | Ré-ajout de `override fun afficherErreur(...)` | Accolade perdue lors d'un patch |

---

## 7. Réflexion critique sur l'apport de l'IAg

### Apports positifs

- **Cohérence architecturale** : Claude a permis d'identifier et de corriger rapidement les violations MVP (logique dans les activités, types concrets au lieu des interfaces) que nous aurions pu manquer.
- **Gestion des migrations BD** : La migration `onUpgrade` avec `ALTER TABLE` aurait été risquée à écrire sans assistance — une erreur aurait détruit les données des utilisateurs.
- **Tests à jour** : Après chaque changement de signature, l'IAg a mis à jour les tests correspondants immédiatement, évitant des erreurs de compilation silencieuses.

### Limites observées

- **Erreurs de contexte** : Certains patches ont causé des régressions (accolade manquante, import retiré trop tôt). Il faut intégrer les patches dans l'ordre et fichier par fichier.
- **Compatibilité API** : L'IAg a initialement suggéré `java.time.LocalDate` sans vérifier le `minSdk` du projet. Il faut toujours vérifier la compatibilité des APIs suggérées.
- **Risque de dépendance** : Sans comprendre les corrections apportées, il aurait été impossible de répondre aux questions du prof lors de la soutenance.

### Conclusion

L'IAg a été utilisée comme outil de support technique et de correction, et non comme substitut à la compréhension. Chaque fichier généré a été lu, testé sur émulateur et validé par rapport aux notes de cours avant intégration.
