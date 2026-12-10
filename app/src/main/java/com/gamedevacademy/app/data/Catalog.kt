package com.gamedevacademy.app.data

import com.gamedevacademy.app.model.Engine
import com.gamedevacademy.app.model.GlossaryEntry
import com.gamedevacademy.app.model.Lesson
import com.gamedevacademy.app.model.QuizQuestion
import com.gamedevacademy.app.model.ResourceLink

val engines = listOf(
    Engine("godot", "Godot 4", "Moteur open source, script GDScript", 0xFF478CBF),
    Engine("gdevelop", "GDevelop 5", "Moteur sans code, par événements", 0xFF3D4DB7)
)

fun lessonsFor(engineId: String): List<Lesson> =
    if (engineId == "godot") godotLessons else gdevelopLessons

fun quizFor(engineId: String): List<QuizQuestion> =
    if (engineId == "godot") godotQuiz else gdevelopQuiz

val glossary = listOf(
    GlossaryEntry("Nœud", "Godot", "Brique de base de toute scène Godot : sprite, corps physique, lumière, caméra... Les nœuds forment un arbre."),
    GlossaryEntry("Scène", "Godot", "Fichier .tscn contenant un arbre de nœuds réutilisable, du simple joueur au niveau complet."),
    GlossaryEntry("GDScript", "Godot", "Langage de script de Godot, proche de Python, exécuté nativement par le moteur."),
    GlossaryEntry("Signal", "Godot", "Message émis par un nœud pour prévenir d'un événement (pressed, body_entered) ; on y connecte des fonctions."),
    GlossaryEntry("CharacterBody2D", "Godot", "Corps 2D déplacé par code avec move_and_slide(), idéal pour un joueur."),
    GlossaryEntry("Area2D", "Godot", "Zone de détection qui émet body_entered et area_entered : pièces, pièges, déclencheurs."),
    GlossaryEntry("Événement", "GDevelop", "Règle composée de conditions et d'actions, évaluée à chaque frame de haut en bas."),
    GlossaryEntry("Objet", "GDevelop", "Type d'élément (sprite, texte...) posé dans les scènes sous forme d'instances."),
    GlossaryEntry("Instance", "GDevelop", "Copie d'un objet placée dans une scène, avec sa position et ses variables propres."),
    GlossaryEntry("Comportement", "GDevelop", "Capacité prête à l'emploi ajoutée à un objet : Plateformer, Physique, Déplacement 8 directions..."),
    GlossaryEntry("Variable globale", "GDevelop", "Variable partagée par toutes les scènes, idéale pour un score total ou des réglages."),
    GlossaryEntry("Instance variable", "GDevelop", "Variable attachée à une instance d'objet, comme la vie d'un ennemi précis.")
)

val resources = listOf(
    ResourceLink("Documentation Godot (FR)", "Godot", "La doc officielle, en français.", "https://docs.godotengine.org/fr/stable/"),
    ResourceLink("Tutoriels officiels Godot", "Godot", "Prise en main guidée : premier jeu 2D, 3D, export.", "https://docs.godotengine.org/fr/stable/getting_started/introduction/index.html"),
    ResourceLink("Godot sur YouTube (KidsCanCode, GDQuest...)", "Godot", "Chaînes pédagogiques de référence pour Godot 4.", "https://www.youtube.com/results?search_query=godot+4+tutorial"),
    ResourceLink("Documentation GDevelop (FR)", "GDevelop", "Wiki officiel en français : objets, événements, comportements.", "https://wiki.gdevelop.io/gdevelop5/fr/"),
    ResourceLink("Tutoriels GDevelop", "GDevelop", "Série de tutoriels officiels, du premier jeu à l'export.", "https://wiki.gdevelop.io/gdevelop5/fr/tutorials/"),
    ResourceLink("GDevelop Play", "GDevelop", "Des milliers de jeux faits avec GDevelop, à jouer et analyser.", "https://gd.games/"),
    ResourceLink("itch.io", "Les deux", "Publie et découvre des jeux indés créés avec Godot et GDevelop.", "https://itch.io/")
)
