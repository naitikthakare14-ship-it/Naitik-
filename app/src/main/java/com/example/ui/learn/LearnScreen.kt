package com.example.ui.learn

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.FinPathSnapshot
import com.example.data.curriculum.FinPathCurriculum
import com.example.data.model.RoadmapStatus
import com.example.ui.components.RoadmapStatusPill

@Composable
fun LearnScreen(
  snapshot: FinPathSnapshot,
  onOpenLesson: (String) -> Unit,
) {
  var searchQuery by rememberSaveable { mutableStateOf("") }
  var selectedLevelFilter by rememberSaveable { mutableIntStateOf(0) } // 0 = All
  var onlySavedNotes by rememberSaveable { mutableStateOf(false) }

  val filteredItems =
    snapshot.roadmap
      .filter { item ->
        val matchesLevel = selectedLevelFilter == 0 || item.lesson.levelNumber == selectedLevelFilter
        val matchesSaved =
          !onlySavedNotes || snapshot.progressMap[item.lesson.id]?.notesBookmarked == true
        val query = searchQuery.trim().lowercase()
        val matchesQuery =
          query.isEmpty() ||
            item.lesson.title.lowercase().contains(query) ||
            item.lesson.subtitle.lowercase().contains(query) ||
            item.lesson.summary.lowercase().contains(query)
        matchesLevel && matchesSaved && matchesQuery
      }
      .sortedWith(compareBy({ it.lesson.levelNumber }, { it.lesson.orderInLevel }))

  LazyColumn(
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    item {
      Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Text("Learning Centre", style = MaterialTheme.typography.headlineMedium)
        Text(
          "Bite-sized lessons with diagrams, Indian examples, readable notes, and quizzes.",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        OutlinedTextField(
          value = searchQuery,
          onValueChange = { searchQuery = it },
          placeholder = { Text("Search UPI, compound interest, IPOs, scams...") },
          leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "Search lessons") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("learn_search_input"),
          shape = RoundedCornerShape(16.dp),
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          item {
            FilterChip(
              selected = selectedLevelFilter == 0 && !onlySavedNotes,
              onClick = {
                selectedLevelFilter = 0
                onlySavedNotes = false
              },
              label = { Text("All (${FinPathCurriculum.allLessons.size})") },
              modifier = Modifier.testTag("filter_all_lessons"),
            )
          }
          item {
            FilterChip(
              selected = onlySavedNotes,
              onClick = { onlySavedNotes = !onlySavedNotes },
              leadingIcon = {
                Icon(Icons.Rounded.Bookmark, contentDescription = null, modifier = Modifier.size(16.dp))
              },
              label = { Text("Saved Notes") },
              modifier = Modifier.testTag("filter_saved_notes"),
            )
          }
          items(FinPathCurriculum.levels) { level ->
            FilterChip(
              selected = selectedLevelFilter == level.number,
              onClick = {
                selectedLevelFilter = if (selectedLevelFilter == level.number) 0 else level.number
              },
              label = { Text("Lvl ${level.number}") },
              modifier = Modifier.testTag("filter_level_${level.number}"),
            )
          }
        }
      }
    }

    if (filteredItems.isEmpty()) {
      item {
        Card(
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              Icons.AutoMirrored.Rounded.MenuBook,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(40.dp),
            )
            Text("No matching lessons", style = MaterialTheme.typography.titleMedium)
            Text(
              if (onlySavedNotes) "Bookmark notes inside any lesson to revisit them quickly here."
              else "Try another search keyword like 'budget', 'UPI', or 'inflation'.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    } else {
      items(filteredItems, key = { it.lesson.id }) { item ->
        val progress = snapshot.progressMap[item.lesson.id]
        val isBookmarked = progress?.notesBookmarked == true

        Card(
          onClick = { onOpenLesson(item.lesson.id) },
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp).testTag("learn_card_${item.lesson.id}"),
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
              Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(50),
              ) {
                Text(
                  text = "Level ${item.lesson.levelNumber} • ${item.lesson.estimatedMinutes} min",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSecondaryContainer,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
              Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                if (isBookmarked) {
                  Icon(
                    Icons.Rounded.Bookmark,
                    contentDescription = "Notes saved",
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(18.dp),
                  )
                }
                if (item.status == RoadmapStatus.COMPLETED || item.status == RoadmapStatus.NEEDS_REVISION) {
                  RoadmapStatusPill(status = item.status)
                }
              }
            }

            Text(item.lesson.title, style = MaterialTheme.typography.titleMedium)
            Text(
              item.lesson.subtitle,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }

    item { Spacer(Modifier.height(16.dp)) }
  }
}
