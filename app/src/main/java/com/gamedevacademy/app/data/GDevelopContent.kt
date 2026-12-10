package com.gamedevacademy.app.data

import com.gamedevacademy.app.model.Lesson
import com.gamedevacademy.app.model.QuizQuestion

val gdevelopLessons = listOf(
    Lesson(
        id = "gd-1",
        engineId = "gdevelop",
        title = "Découvrir GDevelop 5",
        summary = "Un moteur sans code, par événements : tour d'horizon.",
        durationMinutes = 8,
        content = """
            GDevelop 5 est un moteur de jeu gratuit et open source qui ne demande aucune ligne de code : on programme avec des événements en français (ou en anglais) lisibles comme des phrases.

            L'éditeur se compose de :
            - Le gestionnaire de projet : tes scènes, objets et ressources.
            - La scène : tu y glisses tes objets directement.
            - L'onglet Événements : le cerveau du jeu, une liste de conditions et d'actions.

            Crée un compte gratuit pour la sauvegarde en ligne, ou travaille en local. GDevelop fonctionne aussi dans le navigateur, ce qui est pratique sur une petite config.

            Premier réflexe : crée une scène nommée MenuJeu, ajoute un objet Sprite avec une image, et lance l'aperçu avec le bouton Lecture en haut à droite.
        """.trimIndent()
    ),
    Lesson(
        id = "gd-2",
        engineId = "gdevelop",
        title = "Les objets : sprites, textes et formes",
        summary = "Tout ce qui existe à l'écran est un objet.",
        durationMinutes = 10,
        content = """
            Dans GDevelop, un objet est un type d'élément placé dans les scènes :
            - Sprite : une ou plusieurs images, avec des animations nommées.
            - Texte : affiche du texte, police, taille et couleur réglables.
            - Objet 3D ou forme (Tiled, Shape painter) pour les décors et dessins.
            - Objets spéciaux : souris/tactile, caméra, enveloppes (particules), etc.

            Pour créer un objet : clique sur + dans le panneau Objets, choisis Sprite, importe ton image. Une animation peut contenir plusieurs images jouées en boucle.

            Les instances : chaque objet posé dans la scène est une instance, avec ses propres propriétés (position, angle, variables d'instance). Modifie l'objet type et toutes les instances en profitent.

            Astuce : nomme tes objets clairement (Joueur, Piece, Ennemi), tes événements seront beaucoup plus lisibles.
        """.trimIndent()
    ),
    Lesson(
        id = "gd-3",
        engineId = "gdevelop",
        title = "Le système d'événements",
        summary = "Conditions puis actions : la logique sans code.",
        durationMinutes = 15,
        content = """
            Un événement se lit comme une phrase : SI ces conditions sont vraies, ALORS exécute ces actions.

            Exemple classique, faire bouger le joueur :
            Condition : Touche enfoncée → Flèche droite
            Action : Appliquer une force au Joueur, X : 250, Y : 0

            Pour ajouter un événement : clique sur + dans l'onglet Événements, ajoute une condition (clic sur Ajouter une condition), puis une action.

            Événement Sans condition : s'exécute à chaque frame, utile pour la physique ou le score affiché.

            Sous-événements : ajoute-les avec un clic droit sur un événement. Ils ne s'exécutent que si la condition parente est vraie.

            Ordre d'exécution : les événements s'évaluent de haut en bas à chaque frame. Un événement plus haut peut écraser un événement plus bas : garde cette logique en tête quand quelque chose ne fonctionne pas.
        """.trimIndent()
    ),
    Lesson(
        id = "gd-4",
        engineId = "gdevelop",
        title = "Variables et conditions",
        summary = "Score, vie, état du jeu : mémoriser et comparer.",
        durationMinutes = 12,
        content = """
            GDevelop propose trois portées de variables :
            - Variables globales : partagées par toutes les scènes (score total, réglages).
            - Variables de scène : propres à une scène (score du niveau).
            - Variables d'objet : attachées à chaque instance d'un objet (vie d'un ennemi).

            Exemple : compter les pièces ramassées.
            1. Crée une variable de scène Score, nombre, valeur 0.
            2. Condition : Collision entre Joueur et Piece.
            3. Actions : Supprimer Piece ; Ajouter 1 à la variable Score ; Jouer le son piece.wav.

            Afficher le score : événement sans condition avec l'action Modifier le texte de l'objet Texte : "Score : " + Variable(Score).

            Les expressions comme Variable(Score), Random(100) ou TimerElapsedTime("tir") s'utilisent directement dans les champs numériques ou texte.
        """.trimIndent()
    ),
    Lesson(
        id = "gd-5",
        engineId = "gdevelop",
        title = "Comportements prêts à l'emploi",
        summary = "Plateformer, physique, destruction : des super-pouvoirs en un clic.",
        durationMinutes = 12,
        content = """
            Un comportement ajoute des capacités à un objet sans programmer :
            - Plateformer : gravité, saut, double saut pour ton héros.
            - Plateforme : à mettre sur le sol et les murs.
            - Moteur physique : gravité réaliste, rebonds, masses.
            - Déplacement 8 directions : idéal pour un jeu vu de dessus.
            - Détruit hors caméra : nettoie les projectiles sortis de l'écran.
            - Corps dur : empêche deux objets de se traverser.

            Pour ajouter un comportement : sélectionne l'objet dans le panneau Objets, onglet Comportements, clique sur +.

            Avec le comportement Plateformer, tes événements deviennent minimes : Touche enfoncée → Espace, action Sauter. Le comportement gère la gravité et les collisions pour toi.

            Exercice : crée un sol avec le comportement Plateforme, un Joueur avec Plateformer, et teste le saut immédiatement.
        """.trimIndent()
    ),
    Lesson(
        id = "gd-6",
        engineId = "gdevelop",
        title = "Créer un jeu de plateforme",
        summary = "Le tutoriel complet, du sol au drapeau de fin.",
        durationMinutes = 20,
        content = """
            Récapitulatif guidé de ton premier platformer :
            1. Objet Joueur avec comportements Plateformer et Propriétés (vitesse 250, force de saut 600).
            2. Objets Sol et Plateforme avec le comportement Plateforme.
            3. Objet Piece avec une animation de rotation, posé plusieurs fois.
            4. Objet Drapeau pour la fin du niveau.

            Événements clés :
            - Joueur en collision avec Piece → supprimer Piece, Score + 1.
            - Score ≥ nombre de pièces → changer pour la scène Victoire.
            - Joueur en collision avec Ennemi → lancer la scène depuis le début (ou perdre une vie).
            - Joueur en chute (Position Y > 700) → recommencer.

            Finalisation : ajoute un objet Texte pour le HUD, des particules sur les pièces et un fond parallaxe avec deux objets Plateforme décoratifs et le comportement Parallaxe dans les propriétés de calque.
        """.trimIndent()
    ),
    Lesson(
        id = "gd-7",
        engineId = "gdevelop",
        title = "Sons, HUD et export Android",
        summary = "Polir ton jeu et le publier sur mobile.",
        durationMinutes = 10,
        content = """
            Sons : importe un fichier .wav ou .ogg dans les ressources, puis utilise les actions Jouer le son (effets) ou Jouer la musique (musique en boucle, avec le volume réglable).

            HUD : les objets Texte posés sur un calque UI ne bougent pas avec la caméra si le calque a le comportement Caméra non mobile (propriété du calque Base).

            Export Android :
            1. Fichier puis Exporter, choisis Android.
            2. Crée un compte GDevelop si nécessaire (l'export mobile passe par le service en ligne).
            3. Choisis APK pour tester sur ton téléphone, ou Android App Bundle (.aab) pour le Play Store.
            4. Pour le Play Store : prépare une icône, un bandeau, des captures d'écran et remplis la fiche du jeu.

            Teste toujours sur un vrai appareil : le tactile remplace la souris, donc prévois des boutons tactiles pour tes commandes (objets avec condition Tactile ou souris enfoncé).
        """.trimIndent()
    )
)

val gdevelopQuiz = listOf(
    QuizQuestion(
        question = "Comment se programme la logique dans GDevelop 5 ?",
        choices = listOf(
            "Avec du JavaScript uniquement",
            "Avec des événements : conditions puis actions",
            "Avec des blocs visuels type Scratch",
            "Avec des fichiers JSON"
        ),
        correctIndex = 1,
        explanation = "GDevelop repose sur un système d'événements : si conditions, alors actions."
    ),
    QuizQuestion(
        question = "Quelle variable choisir pour un score partagé entre toutes les scènes ?",
        choices = listOf("Variable d'objet", "Variable de scène", "Variable globale", "Variable locale d'événement"),
        correctIndex = 2,
        explanation = "Les variables globales sont accessibles depuis toutes les scènes du jeu."
    ),
    QuizQuestion(
        question = "Quel comportement donne le saut et la gravité à un héros de plateforme ?",
        choices = listOf("Moteur physique", "Déplacement 8 directions", "Plateformer", "Corps dur"),
        correctIndex = 2,
        explanation = "Le comportement Plateformer gère gravité, saut et collisions de type plateforme."
    ),
    QuizQuestion(
        question = "À quel moment un événement sans condition s'exécute-t-il ?",
        choices = listOf("Une seule fois au démarrage", "À chaque frame", "Une fois par seconde", "Jamais"),
        correctIndex = 1,
        explanation = "Sans condition, l'événement s'exécute à chaque image du jeu."
    ),
    QuizQuestion(
        question = "Quel format exporter pour publier sur Google Play ?",
        choices = listOf(".apk", ".exe", ".aab (Android App Bundle)", ".html5"),
        correctIndex = 2,
        explanation = "Google Play exige le format Android App Bundle (.aab)."
    ),
    QuizQuestion(
        question = "Comment identifier chaque instance d'un objet avec une valeur propre (ex : vie d'un ennemi) ?",
        choices = listOf("Une variable globale", "Une variable de scène", "Une variable d'objet", "Un comportement"),
        correctIndex = 2,
        explanation = "Chaque instance possède ses propres variables d'objet."
    )
)
