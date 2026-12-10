package com.gamedevacademy.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gamedevacademy.app.data.ProgressStore
import com.gamedevacademy.app.ui.SurfaceCard
import com.gamedevacademy.app.data.engines
import com.gamedevacademy.app.data.lessonsFor
import com.gamedevacademy.app.data.quizFor

@Composable
fun HomeScreen(
    progress: ProgressStore,
    onOpenLessons: (String) -> Unit,
    onOpenQuiz: (String) -> Unit,
    onOpenGlossary: () -> Unit,
    onOpenResources: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "GameDev Academy",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Apprends à créer des jeux avec Godot et GDevelop 5",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(16.dp))

        engines.forEach { engine ->
            val lessons = lessonsFor(engine.id)
            val done = progress.doneCount(engine.id, lessons)
            val quizBest = progress.bestScore(engine.id)
            val engineColor = Color(engine.colorHex)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { onOpenLessons(engine.id) },
                colors = CardDefaults.cardColors(containerColor = SurfaceCard),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                text = engine.name,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = engineColor
                            )
                            Text(
                                text = engine.tagline,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    LinearProgressIndicator(
                        progress = { if (lessons.isEmpty()) 0f else done.toFloat() / lessons.size },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "$done / ${lessons.size} leçons terminées" +
                            if (quizBest >= 0) "  ·  Quiz : $quizBest/${quizFor(engine.id).size}" else "",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(Modifier.height(12.dp))
                    Row {
                        Button(
                            onClick = { onOpenLessons(engine.id) },
                            colors = ButtonDefaults.buttonColors(containerColor = engineColor),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Leçons")
                        }
                        Spacer(Modifier.width(8.dp))
                        OutlinedButton(
                            onClick = { onOpenQuiz(engine.id) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Quiz")
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = onOpenGlossary, modifier = Modifier.weight(1f)) {
                Text("Glossaire")
            }
            OutlinedButton(onClick = onOpenResources, modifier = Modifier.weight(1f)) {
                Text("Ressources")
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}
