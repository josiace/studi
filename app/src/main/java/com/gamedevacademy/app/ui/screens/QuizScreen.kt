package com.gamedevacademy.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gamedevacademy.app.data.ProgressStore
import com.gamedevacademy.app.data.quizFor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(engineId: String, progress: ProgressStore) {
    val questions = remember(engineId) { quizFor(engineId) }
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var answered by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }

    if (finished) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Quiz terminé !",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Score : $score / ${questions.size}",
                style = MaterialTheme.typography.titleLarge
            )
            val best = progress.bestScore(engineId)
            if (best >= 0) {
                Text(
                    text = "Meilleur score : $best / ${questions.size}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(24.dp))
            Row {
                OutlinedButton(onClick = {
                    index = 0; selected = -1; score = 0; answered = false; finished = false
                }) {
                    Text("Recommencer")
                }
            }
        }
        return
    }

    val question = questions[index]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Question ${index + 1} / ${questions.size}",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = question.question,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.height(16.dp))

        question.choices.forEachIndexed { i, choice ->
            val isCorrect = i == question.correctIndex
            val container = when {
                answered && isCorrect -> MaterialTheme.colorScheme.primaryContainer
                answered && selected == i -> MaterialTheme.colorScheme.errorContainer
                else -> CardDefaults.cardColors().containerColor
            }
            Card(
                onClick = {
                    if (!answered) {
                        selected = i
                        answered = true
                        if (isCorrect) score++
                    }
                },
                colors = CardDefaults.cardColors(containerColor = container),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selected == i,
                        onClick = {
                            if (!answered) {
                                selected = i
                                answered = true
                                if (isCorrect) score++
                            }
                        }
                    )
                    Text(choice, modifier = Modifier.padding(end = 12.dp))
                }
            }
        }

        if (answered) {
            Spacer(Modifier.height(12.dp))
            Text(
                text = question.explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    if (index < questions.lastIndex) {
                        index++
                        selected = -1
                        answered = false
                    } else {
                        progress.saveScore(engineId, score)
                        finished = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (index < questions.lastIndex) "Question suivante" else "Voir mon score")
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}
