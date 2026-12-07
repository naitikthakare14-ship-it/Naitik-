package com.example.ui.roadmap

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.FinPathSnapshot
import com.example.data.curriculum.FinPathCurriculum
import com.example.data.model.RoadmapLessonItem
import com.example.data.model.RoadmapStatus
import com.example.ui.DashboardMetrics
import com.example.ui.components.RoadmapStatusPill

@Composable
fun RoadmapScreen(
  snapshot: FinPathSnapshot,
  metrics: DashboardMetrics,
  onOpenLesson: (String) -> Unit,
) {
  val profile = snapshot.profile
  val expandedLevels = remember { mutableStateMapOf(1 to true, 2 to true, 3 to true) }

  val priorityItems =
    snapshot.roadmap.filter {
      it.status in
        setOf(
          RoadmapStatus.NEEDS_REVISION,
          RoadmapStatus.LEARN_FIRST,
          RoadmapStatus.CURRENT,
          RoadmapStatus.UP_NEXT,
        )
    }.take(5)

  LazyColumn(
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    item {
      Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Text("My Personalised Roadmap", style = MaterialTheme.typography.headlineMedium)

        // Banner Card explaining personalisation
        Card(
          shape = RoundedCornerShape(22.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
          Column {
            Image(
              painter = painterResource(R.drawable.img_roadmap_banner),
              contentDescription = "Learning journey roadmap banner",
              modifier = Modifier.fillMaxWidth().height(130.dp),
              contentScale = ContentScale.Crop,
            )
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Text(
                text =
                  "Tailored for ${profile.ageGroup.label} • ${profile.knowledgeLevel.label} Level",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
              )
              Text(
                text =
                  "Focus areas: ${profile.selectedInterests.joinToString(", ") { it.shortLabel }}.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              LinearProgressIndicator(
                progress = { metrics.roadmapCompletionPercent / 100f },
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(8.dp)),
              )
              Text(
                text =
                  "${metrics.completedLessonsCount} of ${metrics.totalLessonsCount} topics completed (${metrics.roadmapCompletionPercent}%)",
                style = MaterialTheme.typography.labelMedium,
              )
            }
          }
        }

        Text("Your Immediate Path", style = MaterialTheme.typography.titleLarge)
      }
    }

    items(priorityItems, key = { "priority_${it.lesson.id}" }) { item ->
      RoadmapLessonCard(
        item = item,
        onClick = { onOpenLesson(item.lesson.id) },
        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp),
      )
    }

    item {
      Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp).padding(top = 6.dp),
      ) {
        Text("All 6 Learning Levels", style = MaterialTheme.typography.titleLarge)
        Text(
          "Explore every level in order—or jump ahead when you feel ready.",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    items(FinPathCurriculum.levels, key = { "level_${it.number}" }) { level ->
      val levelItems =
        snapshot.roadmap
          .filter { it.lesson.levelNumber == level.number }
          .sortedBy { it.lesson.orderInLevel }
      val doneInLevel = levelItems.count { it.status == RoadmapStatus.COMPLETED }
      val isExpanded = expandedLevels[level.number] ?: false

      Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp),
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
              Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(50),
              ) {
                Text(
                  text = "Level ${level.number} • $doneInLevel/${levelItems.size} done",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onPrimaryContainer,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
              Spacer(Modifier.height(4.dp))
              Text(level.title, style = MaterialTheme.typography.titleMedium)
              Text(
                level.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            IconButton(
              onClick = { expandedLevels[level.number] = !isExpanded },
              modifier = Modifier.testTag("toggle_level_${level.number}"),
            ) {
              Icon(
                imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                contentDescription = if (isExpanded) "Collapse level" else "Expand level",
              )
            }
          }

          if (isExpanded) {
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              levelItems.forEach { item ->
                RoadmapLessonCard(
                  item = item,
                  onClick = { onOpenLesson(item.lesson.id) },
                  modifier = Modifier.fillMaxWidth(),
                  tonalContainer = true,
                )
              }
            }
          }
        }
      }
    }

    item { Spacer(Modifier.height(16.dp)) }
  }
}

@Composable
private fun RoadmapLessonCard(
  item: RoadmapLessonItem,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  tonalContainer: Boolean = false,
) {
  Card(
    onClick = onClick,
    shape = RoundedCornerShape(16.dp),
    colors =
      CardDefaults.cardColors(
        containerColor =
          if (tonalContainer) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
          else MaterialTheme.colorScheme.surface,
      ),
    modifier = modifier.testTag("roadmap_lesson_${item.lesson.id}"),
  ) {
    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "Level ${item.lesson.levelNumber}.${item.lesson.orderInLevel} • ${item.lesson.estimatedMinutes} min • +${item.lesson.xpReward} XP",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        RoadmapStatusPill(status = item.status)
      }
      Text(item.lesson.title, style = MaterialTheme.typography.titleMedium)
      Text(
        item.personalReason,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      if (item.bestScore != null && item.totalQuestions != null) {
        Text(
          text = "Best quiz score: ${item.bestScore}/${item.totalQuestions}",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.primary,
        )
      }
    }
  }
}
