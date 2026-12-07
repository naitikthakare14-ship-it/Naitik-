package com.example.ui.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.FinPathSnapshot
import com.example.data.curriculum.FinPathCurriculum
import com.example.data.model.AgeGroup
import com.example.data.model.KnowledgeLevel
import com.example.data.model.LearningInterest
import com.example.data.model.VoiceLanguage
import com.example.ui.DashboardMetrics
import com.example.ui.audio.rememberFinPathVoicePlayer
import com.example.ui.components.XpAndStreakRow

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
  snapshot: FinPathSnapshot,
  metrics: DashboardMetrics,
  onUpdatePreferences: (AgeGroup, KnowledgeLevel, Set<LearningInterest>, Int) -> Unit,
  onUpdateVoiceLanguage: (VoiceLanguage) -> Unit,
  onResetProgress: () -> Unit,
  onOpenLesson: (String) -> Unit,
) {
  val profile = snapshot.profile
  val voicePlayer = rememberFinPathVoicePlayer()
  var editingPrefs by remember { mutableStateOf(false) }
  var showResetDialog by remember { mutableStateOf(false) }

  var draftAge by remember(profile.ageGroup) { mutableStateOf(profile.ageGroup) }
  var draftLevel by remember(profile.knowledgeLevel) { mutableStateOf(profile.knowledgeLevel) }
  var draftInterests by remember(profile.selectedInterests) { mutableStateOf(profile.selectedInterests) }
  var draftGoalMinutes by remember(profile.dailyGoalMinutes) { mutableIntStateOf(profile.dailyGoalMinutes) }

  LazyColumn(
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    item {
      Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        Text("Student Profile & Badges", style = MaterialTheme.typography.headlineMedium)

        // Student Card
        Card(
          shape = RoundedCornerShape(22.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
          Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = profile.studentName.ifBlank { "FinPath Student" },
                  style = MaterialTheme.typography.titleLarge,
                )
                Text(
                  text = "${profile.ageGroup.label} • ${profile.knowledgeLevel.label}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
              XpAndStreakRow(
                xp = profile.totalXp,
                streakDays = profile.streakDays,
                levelNumber = metrics.learnerLevelNumber,
              )
            }

            LinearProgressIndicator(
              progress = { metrics.xpIntoCurrentLevel.toFloat() / metrics.xpNeededForNextLevel },
              modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(8.dp)),
            )
            Text(
              text =
                "Level ${metrics.learnerLevelNumber}: ${metrics.learnerLevelTitle} (${metrics.xpIntoCurrentLevel}/${metrics.xpNeededForNextLevel} XP to next level)",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        // Achievement Badges
        Text(
          "Achievement Badges (${snapshot.unlockedBadgeIds.size}/${FinPathCurriculum.badges.size})",
          style = MaterialTheme.typography.titleLarge,
        )

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          FinPathCurriculum.badges.chunked(2).forEach { rowBadges ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              rowBadges.forEach { badge ->
                val unlocked = badge.id in snapshot.unlockedBadgeIds
                Card(
                  modifier = Modifier.weight(1f),
                  shape = RoundedCornerShape(18.dp),
                  colors =
                    CardDefaults.cardColors(
                      containerColor =
                        if (unlocked) MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    ),
                  border =
                    if (unlocked) BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary)
                    else null,
                ) {
                  Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      Icon(
                        imageVector = if (unlocked) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                        contentDescription = null,
                        tint =
                          if (unlocked) MaterialTheme.colorScheme.tertiary
                          else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp),
                      )
                      Text(badge.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    }
                    Text(
                      badge.description,
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                }
              }
              if (rowBadges.size == 1) {
                Spacer(Modifier.weight(1f))
              }
            }
          }
        }

        // Topic Mastery Breakdown
        val revisionLessons =
          snapshot.progressMap.values
            .filter { it.needsRevision }
            .mapNotNull { FinPathCurriculum.getLessonById(it.lessonId) }
        val understoodLessons =
          snapshot.progressMap.values
            .filter { it.isCompleted && !it.needsRevision }
            .mapNotNull { FinPathCurriculum.getLessonById(it.lessonId) }

        Text("Topic Performance Summary", style = MaterialTheme.typography.titleLarge)

        Card(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
              "Topics Understood (${understoodLessons.size})",
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.primary,
            )
            if (understoodLessons.isEmpty()) {
              Text(
                "Complete lessons and quizzes to see mastered topics here.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            } else {
              FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                understoodLessons.forEach { l ->
                  FilterChip(
                    selected = true,
                    onClick = { onOpenLesson(l.id) },
                    label = { Text(l.title) },
                    leadingIcon = {
                      Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                  )
                }
              }
            }

            if (revisionLessons.isNotEmpty()) {
              Text(
                "Topics Needing Revision (${revisionLessons.size})",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.error,
              )
              FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                revisionLessons.forEach { l ->
                  OutlinedButton(onClick = { onOpenLesson(l.id) }) {
                    Text("Revise: ${l.title}")
                  }
                }
              }
            }
          }
        }

        // Personalisation Preferences Editor
        Card(
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text("Learning Preferences", style = MaterialTheme.typography.titleMedium)
              OutlinedButton(
                onClick = { editingPrefs = !editingPrefs },
                modifier = Modifier.testTag("profile_edit_prefs_button"),
              ) {
                Icon(Icons.Rounded.Settings, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.size(6.dp))
                Text(if (editingPrefs) "Close" else "Adjust")
              }
            }

            if (editingPrefs) {
              Text("Age Track", style = MaterialTheme.typography.labelLarge)
              FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AgeGroup.entries.forEach { g ->
                  FilterChip(
                    selected = draftAge == g,
                    onClick = { draftAge = g },
                    label = { Text(g.label) },
                  )
                }
              }

              Text("Knowledge Level", style = MaterialTheme.typography.labelLarge)
              FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KnowledgeLevel.entries.forEach { kl ->
                  FilterChip(
                    selected = draftLevel == kl,
                    onClick = { draftLevel = kl },
                    label = { Text(kl.label) },
                  )
                }
              }

              Text("Daily Goal (Minutes)", style = MaterialTheme.typography.labelLarge)
              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(5, 10, 15, 20).forEach { mins ->
                  FilterChip(
                    selected = draftGoalMinutes == mins,
                    onClick = { draftGoalMinutes = mins },
                    label = { Text("$mins min") },
                  )
                }
              }

              Text("Focus Interests", style = MaterialTheme.typography.labelLarge)
              FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LearningInterest.entries.forEach { interest ->
                  val selected = interest in draftInterests
                  FilterChip(
                    selected = selected,
                    onClick = {
                      draftInterests =
                        if (selected && draftInterests.size > 1) draftInterests - interest
                        else draftInterests + interest
                    },
                    label = { Text(interest.shortLabel) },
                  )
                }
              }

              Button(
                onClick = {
                  onUpdatePreferences(draftAge, draftLevel, draftInterests, draftGoalMinutes)
                  editingPrefs = false
                },
                modifier = Modifier.fillMaxWidth().testTag("profile_save_prefs_button"),
                shape = RoundedCornerShape(14.dp),
              ) {
                Text("Update My Roadmap")
              }
            } else {
              Text(
                "Daily Goal: ${profile.dailyGoalMinutes} min • Track: ${profile.ageGroup.label} • Interests: ${profile.selectedInterests.joinToString(", ") { it.shortLabel }}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        // Voice & Language Accessibility Section (English, Hindi, Marathi)
        Card(
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth().testTag("voice_settings_section"),
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                Icons.Rounded.RecordVoiceOver,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
              )
              Column {
                Text("Voice & Audio Language", style = MaterialTheme.typography.titleMedium)
                Text(
                  "Choose your preferred voice for lesson narration across India.",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              VoiceLanguage.entries.forEach { lang ->
                val selected = profile.voiceLanguage == lang
                FilterChip(
                  selected = selected,
                  onClick = {
                    voicePlayer.stop()
                    onUpdateVoiceLanguage(lang)
                  },
                  label = { Text("${lang.displayName}\n${lang.nativeName}") },
                  modifier =
                    Modifier.weight(1f).testTag("voice_lang_${lang.name.lowercase()}"),
                )
              }
            }

            Surface(
              color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
              shape = RoundedCornerShape(14.dp),
            ) {
              Column(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Text(
                  text = profile.voiceLanguage.sampleGreeting,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Button(
                  onClick = {
                    if (voicePlayer.isSpeaking) {
                      voicePlayer.stop()
                    } else {
                      voicePlayer.speak(
                        profile.voiceLanguage.sampleGreeting,
                        profile.voiceLanguage,
                      )
                    }
                  },
                  modifier = Modifier.fillMaxWidth().testTag("voice_test_button"),
                  shape = RoundedCornerShape(12.dp),
                ) {
                  Icon(
                    imageVector =
                      if (voicePlayer.isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                  )
                  Spacer(Modifier.size(8.dp))
                  Text(
                    if (voicePlayer.isSpeaking) "Stop Voice Preview"
                    else "Play ${profile.voiceLanguage.displayName} Voice Sample",
                  )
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
          }
        }

        // Privacy & Teen Safety Card
        Surface(
          color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
          shape = RoundedCornerShape(18.dp),
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Icon(Icons.Rounded.PrivacyTip, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text("Teen Privacy & Safety Guarantee", style = MaterialTheme.typography.titleSmall)
              Text(
                "All learning progress is stored privately on this device. FinPath never collects bank account numbers, UPI PINs, Aadhaar, passwords, or phone numbers, and never executes real financial transactions.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
              )
            }
          }
        }

        OutlinedButton(
          onClick = { showResetDialog = true },
          colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
          modifier = Modifier.fillMaxWidth().testTag("profile_reset_button"),
          shape = RoundedCornerShape(14.dp),
        ) {
          Text("Reset Progress & Redo Onboarding")
        }

        Spacer(Modifier.height(16.dp))
      }
    }
  }

  if (showResetDialog) {
    AlertDialog(
      onDismissRequest = { showResetDialog = false },
      title = { Text("Reset FinPath Progress?") },
      text = {
        Text("This clears your completed lessons, quiz scores, badges, and onboarding preferences on this device.")
      },
      confirmButton = {
        TextButton(
          onClick = {
            showResetDialog = false
            onResetProgress()
          },
          modifier = Modifier.testTag("confirm_reset_button"),
        ) {
          Text("Reset")
        }
      },
      dismissButton = {
        TextButton(onClick = { showResetDialog = false }) { Text("Cancel") }
      },
    )
  }
}
