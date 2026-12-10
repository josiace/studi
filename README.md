# GameDev Academy

Application Android (Kotlin + Jetpack Compose) pour apprendre **Godot 4** et **GDevelop 5**, en français.

## Contenu

- **7 leçons Godot 4** : interface, nœuds/scènes, GDScript, signaux, premier jeu 2D, animations, export.
- **7 leçons GDevelop 5** : découverte, objets, événements, variables, comportements, plateforme, export Android.
- **2 quiz** (6 questions chacun) avec correction expliquée et meilleur score enregistré.
- **Glossaire** des termes essentiels des deux moteurs.
- **Ressources** : liens vers la documentation officielle (docs Godot FR, wiki GDevelop FR, gd.games...).
- **Progression** : leçons terminées et scores de quiz sauvegardés localement (SharedPreferences).

## Compiler l'application

1. Ouvre le dossier dans **Android Studio** (Hedgehog ou plus récent recommandé).
2. Laisse Android Studio télécharger Gradle 8.7 et le SDK Android 34 (sync automatique).
3. Branche un téléphone (mode développeur + débogage USB) ou lance un émulateur.
4. Clique sur **Run** (ou en ligne de commande :

```bash
./gradlew assembleDebug
# APK généré dans app/build/outputs/apk/debug/
```

Note : le wrapper Gradle n'inclut pas de binaire `gradlew` — Android Studio peut en générer un
(File > Sync Project with Gradle Files), ou exécute `gradle wrapper --gradle-version 8.7` si tu as
Gradle installé.

## Structure

```
app/src/main/java/com/gamedevacademy/app/
├── MainActivity.kt        # Navigation + barre inférieure
├── model/Models.kt        # Lesson, QuizQuestion, GlossaryEntry, ResourceLink, Engine
├── data/                  # Contenu pédagogique (Godot, GDevelop), glossaire, progression
└── ui/                    # Thème Compose + écrans (accueil, cours, leçon, quiz, glossaire, ressources)
```

## Modifier le contenu

Toute la matière pédagogique vit dans `data/GodotContent.kt`, `data/GDevelopContent.kt` et
`data/Catalog.kt` : ajoute une `Lesson(...)` ou une `QuizQuestion(...)` et elle apparaît
automatiquement dans l'application.
