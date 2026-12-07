package com.example.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Route
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.home.HomeScreen
import com.example.ui.learn.LearnScreen
import com.example.ui.learn.LessonDetailScreen
import com.example.ui.learn.QuizScreen
import com.example.ui.onboarding.OnboardingScreen
import com.example.ui.practice.PracticeScreen
import com.example.ui.profile.ProfileScreen
import com.example.ui.roadmap.RoadmapScreen

object FinPathRoutes {
  const val HOME = "home"
  const val ROADMAP = "roadmap"
  const val LEARN = "learn"
  const val PRACTICE = "practice"
  const val PROFILE = "profile"
  const val LESSON = "lesson/{lessonId}"
  const val QUIZ = "quiz/{lessonId}"

  fun lessonRoute(lessonId: String) = "lesson/$lessonId"
  fun quizRoute(lessonId: String) = "quiz/$lessonId"
}

private data class TopNavItem(
  val route: String,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
)

private val topNavItems =
  listOf(
    TopNavItem(FinPathRoutes.HOME, "Home", Icons.Rounded.Home, Icons.Outlined.Home),
    TopNavItem(FinPathRoutes.ROADMAP, "My Roadmap", Icons.Rounded.Route, Icons.Outlined.Route),
    TopNavItem(FinPathRoutes.LEARN, "Learn", Icons.AutoMirrored.Rounded.MenuBook, Icons.AutoMirrored.Outlined.MenuBook),
    TopNavItem(FinPathRoutes.PRACTICE, "Practice", Icons.Rounded.Calculate, Icons.Outlined.Calculate),
    TopNavItem(FinPathRoutes.PROFILE, "Profile", Icons.Rounded.Person, Icons.Outlined.Person),
  )

@Composable
fun FinPathApp(viewModel: FinPathViewModel = viewModel()) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()

  when (val current = state) {
    FinPathUiState.Loading -> {
      Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Text(
            text = "FinPath",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
          )
          CircularProgressIndicator()
        }
      }
    }

    FinPathUiState.Onboarding -> {
      OnboardingScreen(
        onFinishOnboarding = { name, age, level, interests, consent, score, total ->
          viewModel.completeOnboarding(name, age, level, interests, consent, score, total)
        },
      )
    }

    is FinPathUiState.Ready -> {
      val navController = rememberNavController()
      val backStackEntry by navController.currentBackStackEntryAsState()
      val currentDestination = backStackEntry?.destination
      val showMainChrome =
        topNavItems.any { item -> currentDestination?.hierarchy?.any { it.route == item.route } == true }

      fun navigateTopLevel(route: String) {
        navController.navigate(route) {
          popUpTo(navController.graph.findStartDestination().id) { saveState = true }
          launchSingleTop = true
          restoreState = true
        }
      }

      BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
          containerColor = MaterialTheme.colorScheme.background,
          bottomBar = {
            if (showMainChrome && !useNavRail) {
              NavigationBar(
                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
              ) {
                topNavItems.forEach { item ->
                  val selected =
                    currentDestination?.hierarchy?.any { it.route == item.route } == true
                  NavigationBarItem(
                    selected = selected,
                    onClick = { navigateTopLevel(item.route) },
                    icon = {
                      Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.label,
                      )
                    },
                    label = { Text(item.label, maxLines = 1) },
                    modifier = Modifier.testTag("nav_${item.route}"),
                  )
                }
              }
            }
          },
        ) { innerPadding ->
          Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            if (showMainChrome && useNavRail) {
              NavigationRail {
                topNavItems.forEach { item ->
                  val selected =
                    currentDestination?.hierarchy?.any { it.route == item.route } == true
                  NavigationRailItem(
                    selected = selected,
                    onClick = { navigateTopLevel(item.route) },
                    icon = {
                      Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.label,
                      )
                    },
                    label = { Text(item.label) },
                    modifier = Modifier.testTag("nav_${item.route}"),
                  )
                }
              }
            }

            NavHost(
              navController = navController,
              startDestination = FinPathRoutes.HOME,
              modifier = Modifier.weight(1f).fillMaxSize(),
            ) {
              composable(FinPathRoutes.HOME) {
                HomeScreen(
                  snapshot = current.snapshot,
                  metrics = current.metrics,
                  onOpenLesson = { id -> navController.navigate(FinPathRoutes.lessonRoute(id)) },
                  onOpenRoadmap = { navigateTopLevel(FinPathRoutes.ROADMAP) },
                  onOpenPractice = { navigateTopLevel(FinPathRoutes.PRACTICE) },
                  onOpenQuiz = { id -> navController.navigate(FinPathRoutes.quizRoute(id)) },
                )
              }
              composable(FinPathRoutes.ROADMAP) {
                RoadmapScreen(
                  snapshot = current.snapshot,
                  metrics = current.metrics,
                  onOpenLesson = { id -> navController.navigate(FinPathRoutes.lessonRoute(id)) },
                )
              }
              composable(FinPathRoutes.LEARN) {
                LearnScreen(
                  snapshot = current.snapshot,
                  onOpenLesson = { id -> navController.navigate(FinPathRoutes.lessonRoute(id)) },
                )
              }
              composable(FinPathRoutes.PRACTICE) {
                PracticeScreen(
                  snapshot = current.snapshot,
                  onBudgetInteracted = { viewModel.notifyBudgetToolUsed() },
                  onAddSpendingEntry = { title, amt, cat ->
                    viewModel.addSpendingEntry(title, amt, cat)
                  },
                  onDeleteSpendingEntry = { id -> viewModel.deleteSpendingEntry(id) },
                )
              }
              composable(FinPathRoutes.PROFILE) {
                ProfileScreen(
                  snapshot = current.snapshot,
                  metrics = current.metrics,
                  onUpdatePreferences = { age, level, interests, goal ->
                    viewModel.updatePreferences(age, level, interests, goal)
                  },
                  onUpdateVoiceLanguage = { lang -> viewModel.updateVoiceLanguage(lang) },
                  onResetProgress = { viewModel.resetAllProgress() },
                  onOpenLesson = { id -> navController.navigate(FinPathRoutes.lessonRoute(id)) },
                )
              }
              composable(
                route = FinPathRoutes.LESSON,
                arguments = listOf(navArgument("lessonId") { type = NavType.StringType }),
              ) { entry ->
                val lessonId = entry.arguments?.getString("lessonId").orEmpty()
                LessonDetailScreen(
                  lessonId = lessonId,
                  snapshot = current.snapshot,
                  onBack = { navController.popBackStack() },
                  onMarkStudied = { id -> viewModel.markLessonStudied(id) },
                  onToggleBookmark = { id -> viewModel.toggleNoteBookmark(id) },
                  onUpdateVoiceLanguage = { lang -> viewModel.updateVoiceLanguage(lang) },
                  onStartQuiz = { id -> navController.navigate(FinPathRoutes.quizRoute(id)) },
                  onOpenRelatedLesson = { id -> navController.navigate(FinPathRoutes.lessonRoute(id)) },
                )
              }
              composable(
                route = FinPathRoutes.QUIZ,
                arguments = listOf(navArgument("lessonId") { type = NavType.StringType }),
              ) { entry ->
                val lessonId = entry.arguments?.getString("lessonId").orEmpty()
                QuizScreen(
                  lessonId = lessonId,
                  onBack = { navController.popBackStack() },
                  onRevisitLesson = { id ->
                    navController.navigate(FinPathRoutes.lessonRoute(id)) {
                      popUpTo(FinPathRoutes.QUIZ) { inclusive = true }
                      launchSingleTop = true
                    }
                  },
                  onSubmitQuiz = { id, score, total ->
                    viewModel.submitQuizAttempt(id, score, total)
                  },
                  onContinueRoadmap = {
                    navController.popBackStack(FinPathRoutes.HOME, inclusive = false)
                    navigateTopLevel(FinPathRoutes.ROADMAP)
                  },
                )
              }
            }
          }
        }
      }
    }
  }
}
