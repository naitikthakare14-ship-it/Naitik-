package com.example.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.FinPathSnapshot
import com.example.data.model.RoadmapStatus
import com.example.ui.DashboardMetrics
import com.example.ui.components.EducationalDisclaimerBanner
import com.example.ui.components.RoadmapStatusPill
import com.example.ui.components.XpAndStreakRow
import com.example.ui.theme.MonoNumberStyle

@Composable
fun HomeScreen(
  snapshot: FinPathSnapshot,
  metrics: DashboardMetrics,
  onOpenLesson: (String) -> Unit,
  onOpenRoadmap: () -> Unit,
  onOpenPractice: () -> Unit,
  onOpenQuiz: (String) -> Unit,
) {
  val profile = snapshot.profile
  val greetingName = profile.studentName.ifBlank { "Learner" }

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
        // Header + XP / Streak
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Hi, $greetingName",
              style = MaterialTheme.typography.headlineMedium,
            )
            Text(
              text = "${metrics.learnerLevelTitle} • ${profile.ageGroup.label}",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          XpAndStreakRow(
            xp = profile.totalXp,
            streakDays = profile.streakDays,
            levelNumber = metrics.learnerLevelNumber,
          )
        }

        // Daily Learning Goal Card
        Card(
          shape = RoundedCornerShape(20.dp),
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
              Text("Today's Learning Goal", style = MaterialTheme.typography.titleMedium)
              Text(
                text = "${profile.todayMinutesLearned} / ${profile.dailyGoalMinutes} min",
                style = MonoNumberStyle,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            val goalProgress =
              (profile.todayMinutesLearned.toFloat() / profile.dailyGoalMinutes.coerceAtLeast(1))
                .coerceIn(0f, 1f)
            LinearProgressIndicator(
              progress = { goalProgress },
              modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(8.dp)),
            )
            Text(
              text =
                if (goalProgress >= 1f)
                  "Daily goal achieved! Steady short sessions build lasting money confidence."
                else
                  "Just ${profile.dailyGoalMinutes - profile.todayMinutesLearned} more minutes to hit today's healthy learning goal.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        // Recommended Next Hero Card
        val nextItem = metrics.recommendedNext
        if (nextItem != null) {
          Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
            modifier = Modifier.fillMaxWidth().testTag("home_recommended_card"),
          ) {
            Column(
              modifier = Modifier.padding(20.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Surface(
                  color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.18f),
                  shape = RoundedCornerShape(50),
                ) {
                  Text(
                    text =
                      when (nextItem.status) {
                        RoadmapStatus.NEEDS_REVISION -> "Recommended Revision"
                        RoadmapStatus.LEARN_FIRST -> "Learn First"
                        else -> "Recommended Next"
                      },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                  )
                }
                Text(
                  text = "Level ${nextItem.lesson.levelNumber} • ${nextItem.lesson.estimatedMinutes} min",
                  style = MaterialTheme.typography.labelMedium,
                  color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                )
              }

              Text(
                text = nextItem.lesson.title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimary,
              )
              Text(
                text = nextItem.personalReason,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
              )

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Button(
                  onClick = { onOpenLesson(nextItem.lesson.id) },
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = MaterialTheme.colorScheme.onPrimary,
                      contentColor = MaterialTheme.colorScheme.primary,
                    ),
                  shape = RoundedCornerShape(14.dp),
                  modifier = Modifier.weight(1f).height(48.dp).testTag("home_start_next_button"),
                ) {
                  Text(
                    text =
                      if (nextItem.status == RoadmapStatus.NEEDS_REVISION) "Revise Lesson"
                      else "Start Lesson",
                    fontWeight = FontWeight.Bold,
                  )
                  Spacer(Modifier.size(6.dp))
                  Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                }

                OutlinedButton(
                  onClick = { onOpenQuiz(nextItem.lesson.id) },
                  colors =
                    ButtonDefaults.outlinedButtonColors(
                      contentColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                  border =
                    androidx.compose.foundation.BorderStroke(
                      1.dp,
                      MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.6f),
                    ),
                  shape = RoundedCornerShape(14.dp),
                  modifier = Modifier.height(48.dp).testTag("home_quick_quiz_button"),
                ) {
                  Icon(Icons.Rounded.Quiz, contentDescription = "Take quiz", modifier = Modifier.size(18.dp))
                }
              }
            }
          }
        }

        // Progress Dashboard Summary Grid
        Text("Your Progress Dashboard", style = MaterialTheme.typography.titleLarge)

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          MetricCard(
            title = "Completed",
            value = "${metrics.completedLessonsCount}/${metrics.totalLessonsCount}",
            subtitle = "${metrics.roadmapCompletionPercent}% roadmap",
            icon = Icons.Rounded.CheckCircle,
            modifier = Modifier.weight(1f),
          )
          MetricCard(
            title = "Quiz Score",
            value = metrics.quizAccuracyPercent?.let { "$it%" } ?: "—",
            subtitle =
              if (metrics.quizAccuracyPercent == null) "Take 1st quiz"
              else "${snapshot.quizAttempts.size} quiz(zes)",
            icon = Icons.Rounded.EmojiEvents,
            modifier = Modifier.weight(1f),
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          MetricCard(
            title = "Understood",
            value = "${metrics.topicsUnderstoodCount}",
            subtitle = "Topics mastered",
            icon = Icons.Rounded.Route,
            modifier = Modifier.weight(1f),
          )
          MetricCard(
            title = "Needs Revision",
            value = "${metrics.topicsNeedingRevisionCount}",
            subtitle =
              if (metrics.topicsNeedingRevisionCount > 0) "Tap Roadmap to review"
              else "All caught up!",
            icon = Icons.Rounded.Refresh,
            modifier = Modifier.weight(1f),
          )
        }

        // Digital Safety & Practice Tools Quick Actions
        Card(
          onClick = { onOpenLesson("l3_online_safety") },
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth().testTag("home_safety_spotlight"),
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Image(
              painter = painterResource(R.drawable.img_safety_shield),
              contentDescription = "UPI and Online Payment Safety illustration",
              modifier = Modifier.size(76.dp).clip(RoundedCornerShape(14.dp)),
              contentScale = ContentScale.Crop,
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text("UPI & Scam Safety Spotlight", style = MaterialTheme.typography.titleMedium)
              Text(
                "Learn why you never enter a UPI PIN to receive money & spot fake links.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Card(
            onClick = onOpenRoadmap,
            shape = RoundedCornerShape(18.dp),
            colors =
              CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            modifier = Modifier.weight(1f).testTag("home_open_roadmap_card"),
          ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
              Icon(
                Icons.Rounded.Route,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
              )
              Text(
                "View Roadmap",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
              )
              Text(
                "6 levels tailored to you",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
              )
            }
          }

          Card(
            onClick = onOpenPractice,
            shape = RoundedCornerShape(18.dp),
            colors =
              CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
            modifier = Modifier.weight(1f).testTag("home_open_practice_card"),
          ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
              Icon(
                Icons.Rounded.Calculate,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onTertiaryContainer,
              )
              Text(
                "Practice Lab",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
              )
              Text(
                "6 interactive ₹ tools",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
              )
            }
          }
        }

        // Up Next Preview
        val upNext =
          snapshot.roadmap
            .filter {
              it.status == RoadmapStatus.UP_NEXT || it.status == RoadmapStatus.NEEDS_REVISION
            }
            .take(3)

        if (upNext.isNotEmpty()) {
          Text("Up Next on Your Path", style = MaterialTheme.typography.titleLarge)
          upNext.forEach { item ->
            Card(
              onClick = { onOpenLesson(item.lesson.id) },
              shape = RoundedCornerShape(18.dp),
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              modifier = Modifier.fillMaxWidth().testTag("home_up_next_${item.lesson.id}"),
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Surface(
                  color = MaterialTheme.colorScheme.primaryContainer,
                  shape = RoundedCornerShape(12.dp),
                  modifier = Modifier.size(44.dp),
                ) {
                  Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                  ) {
                    Text(
                      "L${item.lesson.levelNumber}",
                      style = MaterialTheme.typography.labelLarge,
                      color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                  }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                  Text(item.lesson.title, style = MaterialTheme.typography.titleMedium)
                  Text(
                    item.personalReason,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                RoadmapStatusPill(status = item.status)
              }
            }
          }
        }

        EducationalDisclaimerBanner()
        Spacer(Modifier.height(12.dp))
      }
    }
  }
}

@Composable
private fun MetricCard(
  title: String,
  value: String,
  subtitle: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier,
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
  ) {
    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          title,
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Icon(
          icon,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(18.dp),
        )
      }
      Text(
        value,
        style = MonoNumberStyle.copy(fontSize = MaterialTheme.typography.headlineSmall.fontSize),
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
