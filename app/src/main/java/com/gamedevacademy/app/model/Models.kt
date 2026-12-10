package com.gamedevacademy.app.model

data class Engine(
    val id: String,
    val name: String,
    val tagline: String,
    val colorHex: Long
)

data class Lesson(
    val id: String,
    val engineId: String,
    val title: String,
    val summary: String,
    val durationMinutes: Int,
    val content: String
)

data class QuizQuestion(
    val question: String,
    val choices: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class GlossaryEntry(
    val term: String,
    val engine: String,
    val definition: String
)

data class ResourceLink(
    val name: String,
    val engine: String,
    val description: String,
    val url: String
)
