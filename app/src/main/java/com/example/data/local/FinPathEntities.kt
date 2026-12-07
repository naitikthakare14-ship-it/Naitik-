package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
  @PrimaryKey val lessonId: String,
  val isCompleted: Boolean = false,
  val bestQuizScore: Int = 0,
  val totalQuestions: Int = 0,
  val needsRevision: Boolean = false,
  val notesBookmarked: Boolean = false,
  val lastStudiedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
  @PrimaryKey(autoGenerate = true) val id: Int = 0,
  val lessonId: String,
  val score: Int,
  val totalQuestions: Int,
  val timestamp: Long = System.currentTimeMillis(),
)

@Entity(tableName = "spending_entries")
data class SpendingEntryEntity(
  @PrimaryKey(autoGenerate = true) val id: Int = 0,
  val title: String,
  val amountInr: Int,
  val category: String,
  val dateLabel: String,
  val isSample: Boolean = false,
)

@Entity(tableName = "unlocked_badges")
data class UnlockedBadgeEntity(
  @PrimaryKey val badgeId: String,
  val unlockedAt: Long = System.currentTimeMillis(),
)
