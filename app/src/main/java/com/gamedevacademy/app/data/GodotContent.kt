package com.gamedevacademy.app.data

import com.gamedevacademy.app.model.Lesson
import com.gamedevacademy.app.model.QuizQuestion

val godotLessons = listOf(
    Lesson(
        id = "godot-1",
        engineId = "godot",
        title = "Découvrir Godot 4",
        summary = "Interface, nœuds et scènes : les fondations du moteur.",
        durationMinutes = 10,
        content = """
            Godot 4 est un moteur de jeu gratuit et open source. Tout ce que tu vois dans une scène est un nœud, et les nœuds s'assemblent en arbre.

            L'éditeur se compose de 4 zones principales :
            - La vue Scène (à gauche) : l'arborescence des nœuds de la scène en cours.
            - Le viewport (au centre) : tu y places et déplaces tes objets.
            - Le système de fichiers (en bas à gauche) : tes ressources (images, sons, scripts).
            - L'inspecteur (à droite) : les propriétés du nœud sélectionné.

            Le concept clé : une scène Godot est un arbre de nœuds réutilisable. Un joueur, une porte, un ennemi ou un niveau entier peuvent être des scènes que tu instancie où tu veux.

            Pour créer ton premier projet : Nouveau projet, choisis le Renderer Forward+ pour la 3D ou Mobile pour un jeu mobile, puis clique sur Créer.
        """.trimIndent()
    ),
    Lesson(
        id = "godot-2",
        engineId = "godot",
        title = "Nœuds et scènes en profondeur",
        summary = "Node2D, CharacterBody2D, instanciation et réutilisation.",
        durationMinutes = 12,
        content = """
            Chaque nœud a une fonction précise. Quelques nœuds 2D essentiels :
            - Node2D : nœud de base avec position, rotation et échelle.
            - Sprite2D : affiche une texture (image).
            - CharacterBody2D : corps destiné à être déplacé par du code (joueur, ennemis).
            - RigidBody2D : corps physique simulé (chutes, rebonds).
            - Area2D : détecte des entrées/sorties d'autres corps (zones, pièces, dégâts).
            - CollisionShape2D : définit la forme de collision, toujours enfant d'un corps.

            Bonne pratique : construis une scène par élément de jeu. Un fichier player.tscn contiendra ton CharacterBody2D, son Sprite2D et sa CollisionShape2D.

            Pour réutiliser une scène dans une autre, glisse-la depuis le système de fichiers dans la scène ouverte : tu crées une instance. Modifie le fichier source et toutes les instances se mettent à jour.
        """.trimIndent()
    ),
    Lesson(
        id = "godot-3",
        engineId = "godot",
        title = "GDScript : les bases",
        summary = "Variables, fonctions, mouvement d'un joueur pas à pas.",
        durationMinutes = 15,
        content = """
            GDScript est le langage de Godot : proche de Python, pensé pour le moteur. Un script s'attache à un nœud avec l'icône rouleau de film ou clic droit puis Attacher un script.

            Exemple de déplacement d'un joueur :
            extends CharacterBody2D

            const SPEED = 300.0

            func _physics_process(delta):
                var direction = Input.get_vector("ui_left", "ui_right", "ui_up", "ui_down")
                velocity = direction * SPEED
                move_and_slide()

            Points importants :
            - _ready() est appelé une fois quand le nœud entre dans la scène.
            - _process(delta) est appelé chaque frame ; _physics_process(delta) à intervalle fixe, idéal pour la physique.
            - const déclare une constante, var une variable.
            - L'indentation (tabulation) délimite les blocs, comme en Python.

            Exercice : ajoute un second bloc de code qui fait sauter le joueur quand tu appuies sur ui_accept, en testant is_on_floor().
        """.trimIndent()
    ),
    Lesson(
        id = "godot-4",
        engineId = "godot",
        title = "Signaux : faire communiquer les nœuds",
        summary = "L'observateur à la sauce Godot, sans couplage fort.",
        durationMinutes = 10,
        content = """
            Un signal est un message émis par un nœud quand quelque chose se produit : button.pressed(), area_entered, timer.timeout...

            Pour réagir à un signal, connecte-le à une fonction :
            - Dans l'éditeur : panneau Nœud, double-clic sur le signal, choisis le nœud récepteur.
            - En code : mon_bouton.pressed.connect(_on_button_pressed)

            Exemple avec une pièce qui disparaît :
            extends Area2D

            func _ready():
                body_entered.connect(_on_body_entered)

            func _on_body_entered(body):
                if body.name == "Player":
                    queue_free()

            Tu peux aussi créer tes propres signaux : signal piece_ramassee puis l'émettre avec piece_ramassee.emit(). Le compteur de pièces du HUD peut ainsi être incrémenté sans que la pièce connaisse le HUD.
        """.trimIndent()
    ),
    Lesson(
        id = "godot-5",
        engineId = "godot",
        title = "Premier jeu 2D complet",
        summary = "Joueur, ennemis, pièces et score : ton mini-jeu.",
        durationMinutes = 20,
        content = """
            Plan d'un mini-jeu de collecte :
            1. Scène principale : Node2D + TileMap pour le décor + instances de Player, ennemis et pièces.
            2. Player : CharacterBody2D avec le script de déplacement de la leçon 3.
            3. Pièce : Area2D + Sprite2D + CollisionShape2D. Au body_entered, émets un signal puis queue_free().
            4. HUD : CanvasLayer + Label. Le script du niveau écoute les pièces et met à jour le score :
               score += 1
               label.text = "Pièces : %d" % score
            5. Ennemi : CharacterBody2D ou AnimatedSprite2D + Area2D ; au contact, recharge la scène :
               get_tree().reload_current_scene()

            Astuces :
            - Utilise des groupes (Groupes dans l'inspecteur) pour identifier des nœuds : body.is_in_group("ennemi").
            - Place les éléments dans un nœud YSort ou règle le tri en Y pour la profondeur 2D.
            - Teste souvent avec F5 (F6 pour la scène courante).
        """.trimIndent()
    ),
    Lesson(
        id = "godot-6",
        engineId = "godot",
        title = "Animations et polish",
        summary = "AnimatedSprite2D, Tween et effets sonores.",
        durationMinutes = 12,
        content = """
            AnimatedSprite2D joue des animations issues d'un SpriteFrames. Importe ta planche de sprites, crée les animations idle, run, jump, puis change d'animation en code :
            if velocity.length() > 0:
                anim.play("run")
            else:
                anim.play("idle")

            Un AnimationPlayer anime n'importe quelle propriété : position, échelle, couleur, lumière... Parfait pour les cinématiques et les portes.

            Les Tween créent des animations à la volée :
            var tween = create_tween()
            tween.tween_property(piece, "position:y", -30, 0.3)
            tween.tween_property(piece, "modulate:a", 0.0, 0.2)

            Pour le son : nœud AudioStreamPlayer, glisse un fichier .wav ou .ogg dans la propriété Stream, puis play(). Un AudioStreamPlayer2D atténue le son selon la distance : idéal pour les effets positionnels.
        """.trimIndent()
    ),
    Lesson(
        id = "godot-7",
        engineId = "godot",
        title = "Exporter ton jeu Godot",
        summary = "Templates d'export, Android et bureautique.",
        durationMinutes = 8,
        content = """
            Pour exporter, Godot a besoin des templates d'export correspondant à ta version : Éditeur puis Gérer les modèles d'export, télécharge-les (une seule fois).

            Projet puis Exporter, ajoute une cible :
            - Windows/Linux/macOS : un exécutable autonome.
            - Android : installe Android Studio et le SDK, configure le chemin du SDK dans les paramètres de l'éditeur, crée un keystore de debug, puis exporte un .apk pour tester ou un .aab pour le Play Store.
            - Web : un dossier HTML5 à déposer sur un hébergement.

            Vérifie les presets de résolution (Projet puis Paramètres du projet, Affichage, Fenêtre) et pense à tester sur un vrai appareil pour les jeux mobiles.
        """.trimIndent()
    )
)

val godotQuiz = listOf(
    QuizQuestion(
        question = "Quel nœud utilise-t-on pour un joueur contrôlé par du code en 2D ?",
        choices = listOf("RigidBody2D", "CharacterBody2D", "StaticBody2D", "Area2D"),
        correctIndex = 1,
        explanation = "CharacterBody2D est conçu pour être déplacé par script avec move_and_slide()."
    ),
    QuizQuestion(
        question = "Quelle fonction est appelée à intervalle physique fixe ?",
        choices = listOf("_ready()", "_process()", "_physics_process()", "_input()"),
        correctIndex = 2,
        explanation = "_physics_process(delta) tourne à intervalle fixe, idéal pour la physique."
    ),
    QuizQuestion(
        question = "Comment connecter un signal en GDScript ?",
        choices = listOf(
            "mon_noeud.add_signal(ma_fonction)",
            "mon_noeud.signal.connect(ma_fonction)",
            "connect(mon_noeud, ma_fonction)",
            "listen(mon_noeud.signal, ma_fonction)"
        ),
        correctIndex = 1,
        explanation = "La syntaxe est mon_noeud.le_signal.connect(ma_fonction)."
    ),
    QuizQuestion(
        question = "Que fait queue_free() ?",
        choices = listOf(
            "Met le nœud en pause",
            "Supprime le nœud en fin de frame",
            "Recharge la scène",
            "Libère la mémoire du projet"
        ),
        correctIndex = 1,
        explanation = "queue_free() supprime le nœud en toute sécurité en fin de frame."
    ),
    QuizQuestion(
        question = "Quelle extension porte une scène Godot ?",
        choices = listOf(".godot", ".tscn", ".scn", ".scene"),
        correctIndex = 1,
        explanation = "Les scènes Godot sont des fichiers texte .tscn."
    ),
    QuizQuestion(
        question = "Quel nœud permet de détecter l'entrée d'un corps dans une zone ?",
        choices = listOf("Timer", "Area2D", "Label", "CanvasLayer"),
        correctIndex = 1,
        explanation = "Area2D émet body_entered et area_entered quand un corps ou une zone entre."
    )
)
