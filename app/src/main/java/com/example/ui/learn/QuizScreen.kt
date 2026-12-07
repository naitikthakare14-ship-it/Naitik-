package com.example.ui.learn

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.FinPathCurriculum
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
  lessonId: String,
  onBack: () -> Unit,
  onRevisitLesson: (String) -> Unit,
  onSubmitQuiz: (lessonId: String, score: Int, total: Int) -> Unit,
  onContinueRoadmap: () -> Unit,
) {
  val lesson = FinPathCurriculum.getLessonById(lessonId)
  if (lesson == null || lesson.quizQuestions.isEmpty()) {
    Scaffold(
      topBar = {
        TopAppBar(
          title = { Text("Quiz") },
          navigationIcon = {
            IconButton(onClick = onBack) {
              Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
          },
        )
      },
    ) { padding ->
      Column(
        modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Text("Quiz unavailable for this lesson.")
        Spacer(Modifier.height(12.dp))
        Button(onClick = onBack) { Text("Back") }
      }
    }
    return
  }

  val questions = lesson.quizQuestions
  var currentIndex by remember(lesson.id) { mutableIntStateOf(0) }
  var selectedOption by remember(lesson.id) { mutableStateOf<Int?>(null) }
  var score by remember(lesson.id) { mutableIntStateOf(0) }
  var finished by remember(lesson.id) { mutableStateOf(false) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Quiz: ${lesson.title}") },
        navigationIcon = {
          IconButton(onClick = onBack, modifier = Modifier.testTag("quiz_back_button")) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
          }
        },
      )
    },
  ) { innerPadding ->
    Column(
      modifier =
        Modifier.fillMaxSize()
          .padding(innerPadding)
          .verticalScroll(rememberScrollState()),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .widthIn(max = 680.dp)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        if (!finished) {
          val q = questions[currentIndex]

          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            LinearProgressIndicator(
              progress = { (currentIndex + 1f) / questions.size },
              modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(8.dp)),
            )
            Text(
              "${currentIndex + 1}/${questions.size}",
              style = MaterialTheme.typography.labelMedium,
            )
          }

          Text(q.prompt, style = MaterialTheme.typography.titleLarge)

          q.options.forEachIndexed { idx, optionText ->
            val answered = selectedOption != null
            val isSelected = selectedOption == idx
            val isCorrect = idx == q.correctIndex

            val bgColor =
              when {
                !answered -> MaterialTheme.colorScheme.surface
                isCorrect -> SuccessContainer
                isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                else -> MaterialTheme.colorScheme.surface
              }

            val borderColor =
              when {
                !answered -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                isCorrect -> SuccessGreen
                isSelected && !isCorrect -> MaterialTheme.colorScheme.error
                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
              }

            Card(
              onClick = {
                if (selectedOption == null) {
                  selectedOption = idx
                  if (idx == q.correctIndex) {
                    score += 1
                  }
                }
              },
              shape = RoundedCornerShape(16.dp),
              colors = CardDefaults.cardColors(containerColor = bgColor),
              border = BorderStroke(1.5.dp, borderColor),
              modifier = Modifier.fillMaxWidth().testTag("quiz_option_$idx"),
            ) {
              Text(
                text = optionText,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(16.dp),
              )
            }
          }

          if (selectedOption != null) {
            val isRight = selectedOption == q.correctIndex
            Surface(
              color =
                if (isRight) SuccessContainer else WarningContainer,
              shape = RoundedCornerShape(16.dp),
            ) {
              Column(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Text(
                  text = if (isRight) "Correct!" else "Not quite — explanation:",
                  style = MaterialTheme.typography.labelLarge,
                  color = if (isRight) SuccessGreen else WarningAmber,
                )
                Text(
                  text = q.explanation,
                  style = MaterialTheme.typography.bodyMedium,
                )
              }
            }

            Button(
              onClick = {
                if (currentIndex < questions.lastIndex) {
                  currentIndex += 1
                  selectedOption = null
                } else {
                  finished = true
                  onSubmitQuiz(lesson.id, score, questions.size)
                }
              },
              modifier = Modifier.fillMaxWidth().height(54.dp).testTag("quiz_next_button"),
              shape = RoundedCornerShape(16.dp),
            ) {
              Text(
                if (currentIndex < questions.lastIndex) "Next Question" else "See Quiz Results",
              )
            }
          }
        } else {
          val passed = (score.toFloat() / questions.size) >= 0.67f
          Card(
            shape = RoundedCornerShape(24.dp),
            colors =
              CardDefaults.cardColors(
                containerColor =
                  if (passed) MaterialTheme.colorScheme.primaryContainer
                  else WarningContainer,
              ),
            modifier = Modifier.fillMaxWidth().testTag("quiz_results_card"),
          ) {
            Column(
              modifier = Modifier.fillMaxWidth().padding(24.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Icon(
                imageVector = if (passed) Icons.Rounded.EmojiEvents else Icons.Rounded.Refresh,
                contentDescription = null,
                tint = if (passed) MaterialTheme.colorScheme.primary else WarningAmber,
                modifier = Modifier.size(48.dp),
              )
              Text(
                text = "You scored $score out of ${questions.size}",
                style = MaterialTheme.typography.headlineSmall,
              )
              Text(
                text =
                  if (passed) {
                    "Great job! Topic marked as understood and XP added to your profile."
                  } else {
                    "We recommend revisiting '${lesson.title}' notes and retrying this quiz—we've added it to your Revision list."
                  },
                style = MaterialTheme.typography.bodyMedium,
              )
            }
          }

          if (!passed) {
            Button(
              onClick = { onRevisitLesson(lesson.id) },
              modifier = Modifier.fillMaxWidth().height(54.dp).testTag("quiz_revise_lesson_button"),
              shape = RoundedCornerShape(16.dp),
            ) {
              Text("Revisit '${lesson.title}' Lesson")
            }
            OutlinedButton(
              onClick = {
                currentIndex = 0
                selectedOption = null
                score = 0
                finished = false
              },
              modifier = Modifier.fillMaxWidth().height(48.dp).testTag("quiz_retry_button"),
              shape = RoundedCornerShape(14.dp),
            ) {
              Text("Retry Quiz Now")
            }
          } else {
            Button(
              onClick = onContinueRoadmap,
              modifier = Modifier.fillMaxWidth().height(54.dp).testTag("quiz_continue_roadmap_button"),
              shape = RoundedCornerShape(16.dp),
            ) {
              Icon(Icons.Rounded.CheckCircle, contentDescription = null)
              Spacer(Modifier.size(8.dp))
              Text("Continue My Roadmap")
            }
          }
        }
      }
    }
  }
}
