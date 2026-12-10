package com.gamedevacademy.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gamedevacademy.app.data.ProgressStore
import com.gamedevacademy.app.data.godotLessons
import com.gamedevacademy.app.data.gdevelopLessons
import com.gamedevacademy.app.model.Lesson

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    lessonId: String,
    progress: ProgressStore,
    onBack: () -> Unit
) {
    val lesson = remember(lessonId) {
        (godotLessons + gdevelopLessons).firstOrNull { it.id == lessonId }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(lesson?.title ?: "Leçon") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        }
    ) { padding ->
        if (lesson == null) {
            Text(
                text = "Leçon introuvable.",
                modifier = Modifier.padding(padding).padding(16.dp)
            )
            return@Scaffold
        }
        LessonDetail(lesson, progress, padding)
    }
}

@Composable
private fun LessonDetail(lesson: Lesson, progress: ProgressStore, padding: androidx.compose.foundation.layout.PaddingValues) {
    var done by remember(lesson.id) { mutableStateOf(progress.isLessonDone(lesson.id)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = lesson.summary,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = "Environ ${lesson.durationMinutes} minutes de lecture",
            style = MaterialTheme.typography.labelMedium
        )
        Spacer(Modifier.height(16.dp))

        lesson.content.split("\n\n").forEach { paragraph ->
            val isCode = paragraph.contains("func ") || paragraph.contains("extends ") ||
                paragraph.contains("extends CharacterBody2D") || paragraph.contains("tween_")
            if (isCode) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Text(
                        text = paragraph,
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                        modifier = Modifier.padding(12.dp)
                    )
                }
            } else {
                Text(
                    text = paragraph,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                done = !done
                progress.setLessonDone(lesson.id, done)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            if (done) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Check, contentDescription = null)
                    Spacer(Modifier.padding(horizontal = 4.dp))
                    Text("Leçon terminée — cliquer pour réinitialiser")
                }
            } else {
                Text("Marquer comme terminée")
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}
