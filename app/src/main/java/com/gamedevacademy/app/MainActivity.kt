package com.gamedevacademy.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.School
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.gamedevacademy.app.data.ProgressStore
import com.gamedevacademy.app.ui.GameDevAcademyTheme
import com.gamedevacademy.app.ui.screens.GlossaryScreen
import com.gamedevacademy.app.ui.screens.HomeScreen
import com.gamedevacademy.app.ui.screens.LessonDetailScreen
import com.gamedevacademy.app.ui.screens.LessonListScreen
import com.gamedevacademy.app.ui.screens.QuizScreen
import com.gamedevacademy.app.ui.screens.ResourcesScreen

object Routes {
    const val HOME = "home"
    const val LESSONS = "lessons/{engineId}"
    const val LESSON = "lesson/{lessonId}"
    const val QUIZ = "quiz/{engineId}"
    const val GLOSSARY = "glossary"
    const val RESOURCES = "resources"

    fun lessons(engineId: String) = "lessons/$engineId"
    fun lesson(lessonId: String) = "lesson/$lessonId"
    fun quiz(engineId: String) = "quiz/$engineId"
}

private data class BottomItem(
    val route: String,
    val target: String,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val progress = ProgressStore(applicationContext)
        setContent {
            GameDevAcademyTheme {
                GameDevApp(progress)
            }
        }
    }
}

@Composable
fun GameDevApp(progress: ProgressStore) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val bottomItems = listOf(
        BottomItem(Routes.HOME, Routes.HOME, "Accueil", Icons.Outlined.Home, Icons.Filled.Home),
        BottomItem(Routes.LESSONS, Routes.lessons("godot"), "Cours", Icons.AutoMirrored.Outlined.MenuBook, Icons.AutoMirrored.Filled.MenuBook),
        BottomItem(Routes.GLOSSARY, Routes.GLOSSARY, "Glossaire", Icons.Outlined.School, Icons.Filled.School),
        BottomItem(Routes.RESOURCES, Routes.RESOURCES, "Ressources", Icons.Outlined.Public, Icons.Filled.Public)
    )

    Scaffold(
        bottomBar = {
            if (currentRoute in bottomItems.map { it.route }) {
                NavigationBar {
                    bottomItems.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.target) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    if (selected) item.selectedIcon else item.icon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    progress = progress,
                    onOpenLessons = { engineId -> navController.navigate(Routes.lessons(engineId)) },
                    onOpenQuiz = { engineId -> navController.navigate(Routes.quiz(engineId)) },
                    onOpenGlossary = { navController.navigate(Routes.GLOSSARY) },
                    onOpenResources = { navController.navigate(Routes.RESOURCES) }
                )
            }
            composable(Routes.LESSONS) { entry ->
                val engineId = entry.arguments?.getString("engineId") ?: "godot"
                LessonListScreen(
                    engineId = engineId,
                    progress = progress,
                    onOpenLesson = { lessonId -> navController.navigate(Routes.lesson(lessonId)) },
                    onOpenQuiz = { navController.navigate(Routes.quiz(engineId)) }
                )
            }
            composable(Routes.LESSON) { entry ->
                val lessonId = entry.arguments?.getString("lessonId") ?: ""
                LessonDetailScreen(
                    lessonId = lessonId,
                    progress = progress,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Routes.QUIZ) { entry ->
                val engineId = entry.arguments?.getString("engineId") ?: "godot"
                QuizScreen(engineId = engineId, progress = progress)
            }
            composable(Routes.GLOSSARY) { GlossaryScreen() }
            composable(Routes.RESOURCES) { ResourcesScreen() }
        }
    }
}
