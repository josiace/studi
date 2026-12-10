package com.gamedevacademy.app.data

import android.content.Context

class ProgressStore(context: Context) {

    private val prefs = context.getSharedPreferences("progress", Context.MODE_PRIVATE)

    fun isLessonDone(lessonId: String): Boolean =
        prefs.getBoolean(lessonId, false)

    fun setLessonDone(lessonId: String, done: Boolean) {
        prefs.edit().putBoolean(lessonId, done).apply()
    }

    fun doneCount(engineId: String, lessons: List<com.gamedevacademy.app.model.Lesson>): Int =
        lessons.count { isLessonDone(it.id) }

    fun bestScore(quizId: String): Int = prefs.getInt("quiz_$quizId", -1)

    fun saveScore(quizId: String, score: Int) {
        if (score > bestScore(quizId)) {
            prefs.edit().putInt("quiz_$quizId", score).apply()
        }
    }
}
