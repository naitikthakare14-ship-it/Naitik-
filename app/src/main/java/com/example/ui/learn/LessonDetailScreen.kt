package com.example.ui.learn

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.FinPathSnapshot
import com.example.data.curriculum.FinPathCurriculum
import com.example.data.model.VoiceLanguage
import com.example.ui.audio.rememberFinPathVoicePlayer
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun LessonDetailScreen(
  lessonId: String,
  snapshot: FinPathSnapshot,
  onBack: () -> Unit,
  onMarkStudied: (String) -> Unit,
  onToggleBookmark: (String) -> Unit,
  onUpdateVoiceLanguage: (VoiceLanguage) -> Unit,
  onStartQuiz: (String) -> Unit,
  onOpenRelatedLesson: (String) -> Unit,
) {
  val lesson = FinPathCurriculum.getLessonById(lessonId)
  if (lesson == null) {
    Scaffold(
      topBar = {
        TopAppBar(
          title = { Text("Lesson Not Found") },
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
        Text("This lesson could not be loaded.", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))
        Button(onClick = onBack) { Text("Return to Learning Centre") }
      }
    }
    return
  }

  val progress = snapshot.progressMap[lesson.id]
  val isBookmarked = progress?.notesBookmarked == true
  val isCompleted = progress?.isCompleted == true
  val voicePlayer = rememberFinPathVoicePlayer()
  val activeVoice = snapshot.profile.voiceLanguage

  // Interactive Video Lesson Walkthrough state
  var activeChapter by remember(lesson.id) { mutableIntStateOf(0) }
  var isPlayingWalkthrough by remember(lesson.id) { mutableStateOf(false) }

  LaunchedEffect(isPlayingWalkthrough, activeChapter) {
    if (isPlayingWalkthrough && lesson.videoChapters.isNotEmpty()) {
      delay(4000L)
      if (activeChapter < lesson.videoChapters.lastIndex) {
        activeChapter += 1
      } else {
        isPlayingWalkthrough = false
      }
    }
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            "Level ${lesson.levelNumber} • ${lesson.estimatedMinutes} min",
            style = MaterialTheme.typography.titleMedium,
          )
        },
        navigationIcon = {
          IconButton(onClick = onBack, modifier = Modifier.testTag("lesson_back_button")) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
          }
        },
        actions = {
          IconButton(
            onClick = { onToggleBookmark(lesson.id) },
            modifier = Modifier.testTag("lesson_bookmark_button"),
          ) {
            Icon(
              imageVector =
                if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
              contentDescription = if (isBookmarked) "Remove saved notes" else "Save notes",
              tint =
                if (isBookmarked) MaterialTheme.colorScheme.tertiary
                else MaterialTheme.colorScheme.onSurface,
            )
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
            .widthIn(max = 720.dp)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        // Title + Completion status
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            shape = RoundedCornerShape(50),
          ) {
            Text(
              text = "+${lesson.xpReward} XP • Age ${lesson.minRecommendedAge}+",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onPrimaryContainer,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            )
          }
          if (isCompleted) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                Icons.Rounded.CheckCircle,
                contentDescription = "Completed",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
              )
              Text(
                "Completed",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
              )
            }
          }
        }

        Text(lesson.title, style = MaterialTheme.typography.headlineMedium)
        Text(
          lesson.subtitle,
          style = MaterialTheme.typography.bodyLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        // Voice Narration Bar (English / Hindi / Marathi)
        Card(
          shape = RoundedCornerShape(18.dp),
          colors =
            CardDefaults.cardColors(
              containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
            ),
          modifier = Modifier.fillMaxWidth().testTag("lesson_voice_bar"),
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                "Listen in Your Voice",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
              )
              OutlinedButton(
                onClick = {
                  if (voicePlayer.isSpeaking) {
                    voicePlayer.stop()
                  } else {
                    val script =
                      when (activeVoice) {
                        VoiceLanguage.HINDI ->
                          "${activeVoice.sampleGreeting} ${lesson.title}. ${lesson.summary} ${lesson.keyTakeaways.joinToString(" ")}"
                        VoiceLanguage.MARATHI ->
                          "${activeVoice.sampleGreeting} ${lesson.title}. ${lesson.summary} ${lesson.keyTakeaways.joinToString(" ")}"
                        VoiceLanguage.ENGLISH ->
                          "${lesson.title}. ${lesson.summary} ${lesson.coreConcept} Example: ${lesson.indianExampleBody}"
                      }
                    voicePlayer.speak(script, activeVoice)
                  }
                },
                modifier = Modifier.testTag("lesson_listen_button"),
              ) {
                Icon(
                  imageVector =
                    if (voicePlayer.isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                  contentDescription = null,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(Modifier.size(6.dp))
                Text(if (voicePlayer.isSpeaking) "Stop" else "Listen")
              }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              VoiceLanguage.entries.forEach { lang ->
                FilterChip(
                  selected = activeVoice == lang,
                  onClick = {
                    voicePlayer.stop()
                    onUpdateVoiceLanguage(lang)
                  },
                  label = { Text(lang.nativeName) },
                  modifier = Modifier.testTag("lesson_voice_${lang.name.lowercase()}"),
                )
              }
            }
            if (voicePlayer.statusMessage != null) {
              Text(
                text = voicePlayer.statusMessage!!,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
              )
            }
          }
        }

        // Core Summary & Concept
        Card(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Text("In Simple Words", style = MaterialTheme.typography.titleMedium)
            Text(lesson.summary, style = MaterialTheme.typography.bodyLarge)
            Text(
              lesson.coreConcept,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        // Visual Diagram
        LessonVisualDiagram(diagramType = lesson.diagramType)

        // Everyday Indian Life Example
        Card(
          shape = RoundedCornerShape(18.dp),
          colors =
            CardDefaults.cardColors(
              containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
            ),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                Icons.Rounded.Lightbulb,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
              )
              Text(
                text = "Everyday Indian Example: ${lesson.indianExampleTitle}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
              )
            }
            Text(lesson.indianExampleBody, style = MaterialTheme.typography.bodyMedium)
          }
        }

        // Interactive Video Lesson Walkthrough Player
        if (lesson.videoChapters.isNotEmpty()) {
          val currentChap = lesson.videoChapters[activeChapter]
          Card(
            shape = RoundedCornerShape(20.dp),
            colors =
              CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    "Interactive Video Lesson Walkthrough",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                  )
                  Text(
                    lesson.videoWalkthroughTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                  )
                }
                IconButton(
                  onClick = { isPlayingWalkthrough = !isPlayingWalkthrough },
                  modifier = Modifier.testTag("walkthrough_play_button"),
                ) {
                  Icon(
                    imageVector =
                      if (isPlayingWalkthrough) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                    contentDescription = if (isPlayingWalkthrough) "Pause walkthrough" else "Play walkthrough",
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                  )
                }
              }

              LinearProgressIndicator(
                progress = { (activeChapter + 1f) / lesson.videoChapters.size },
                modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(6.dp)),
              )

              Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                shape = RoundedCornerShape(14.dp),
              ) {
                Column(
                  modifier = Modifier.fillMaxWidth().padding(12.dp),
                  verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Text(
                    "${currentChap.timestamp} • ${currentChap.title}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                  )
                  Text(currentChap.narration, style = MaterialTheme.typography.bodyMedium)
                }
              }

              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                lesson.videoChapters.forEachIndexed { idx, chap ->
                  AssistChip(
                    onClick = {
                      activeChapter = idx
                      isPlayingWalkthrough = false
                    },
                    label = { Text(chap.timestamp) },
                  )
                }
              }
            }
          }
        }

        // Readable Notes
        Card(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text("Readable Summary Notes", style = MaterialTheme.typography.titleMedium)
              OutlinedButton(
                onClick = { onToggleBookmark(lesson.id) },
                modifier = Modifier.testTag("notes_save_button"),
              ) {
                Text(if (isBookmarked) "Saved" else "Save Notes")
              }
            }
            lesson.readableNotes.forEach { note ->
              Text("• $note", style = MaterialTheme.typography.bodyMedium)
            }
          }
        }

        // Key Takeaways
        Card(
          shape = RoundedCornerShape(18.dp),
          colors =
            CardDefaults.cardColors(
              containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
            ),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text("Key Takeaways", style = MaterialTheme.typography.titleMedium)
            lesson.keyTakeaways.forEachIndexed { idx, takeaway ->
              Text(
                "${idx + 1}. $takeaway",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
              )
            }
          }
        }

        // Safety Note if present
        if (lesson.safetyNote != null) {
          Surface(
            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f),
            shape = RoundedCornerShape(16.dp),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Icon(
                Icons.Rounded.Security,
                contentDescription = "Safety note",
                tint = MaterialTheme.colorScheme.error,
              )
              Text(
                lesson.safetyNote,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onErrorContainer,
              )
            }
          }
        }

        // Related Lessons
        val related = lesson.relatedLessonIds.mapNotNull { FinPathCurriculum.getLessonById(it) }
        if (related.isNotEmpty()) {
          Text("Related Lessons", style = MaterialTheme.typography.titleMedium)
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            related.forEach { rel ->
              AssistChip(
                onClick = { onOpenRelatedLesson(rel.id) },
                label = { Text(rel.title) },
              )
            }
          }
        }

        // Bottom CTAs
        Button(
          onClick = {
            onMarkStudied(lesson.id)
            onStartQuiz(lesson.id)
          },
          modifier = Modifier.fillMaxWidth().height(54.dp).testTag("lesson_take_quiz_button"),
          shape = RoundedCornerShape(16.dp),
        ) {
          Icon(Icons.Rounded.Quiz, contentDescription = null)
          Spacer(Modifier.size(8.dp))
          Text(
            text = "Take Lesson Quiz (${lesson.quizQuestions.size} Qs)",
            style = MaterialTheme.typography.labelLarge,
          )
        }

        if (!isCompleted) {
          OutlinedButton(
            onClick = { onMarkStudied(lesson.id) },
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("lesson_mark_done_button"),
            shape = RoundedCornerShape(14.dp),
          ) {
            Text("Mark Lesson as Read (+${lesson.xpReward} XP)")
          }
        }

        Spacer(Modifier.height(16.dp))
      }
    }
  }
}
