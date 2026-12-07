package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FinPathDao {
  @Query("SELECT * FROM lesson_progress")
  fun observeAllLessonProgress(): Flow<List<LessonProgressEntity>>

  @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId")
  fun observeLessonProgress(lessonId: String): Flow<LessonProgressEntity?>

  @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId")
  suspend fun getLessonProgressOnce(lessonId: String): LessonProgressEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertLessonProgress(progress: LessonProgressEntity)

  @Query("DELETE FROM lesson_progress")
  suspend fun clearLessonProgress()

  @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
  fun observeAllQuizAttempts(): Flow<List<QuizAttemptEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

  @Query("DELETE FROM quiz_attempts")
  suspend fun clearQuizAttempts()

  @Query("SELECT * FROM spending_entries ORDER BY id DESC")
  fun observeSpendingEntries(): Flow<List<SpendingEntryEntity>>

  @Query("SELECT COUNT(*) FROM spending_entries")
  suspend fun getSpendingCount(): Int

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertSpendingEntry(entry: SpendingEntryEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertSpendingEntries(entries: List<SpendingEntryEntity>)

  @Query("DELETE FROM spending_entries WHERE id = :id")
  suspend fun deleteSpendingEntryById(id: Int)

  @Query("DELETE FROM spending_entries")
  suspend fun clearSpendingEntries()

  @Query("SELECT * FROM unlocked_badges ORDER BY unlockedAt DESC")
  fun observeUnlockedBadges(): Flow<List<UnlockedBadgeEntity>>

  @Query("SELECT EXISTS(SELECT 1 FROM unlocked_badges WHERE badgeId = :badgeId)")
  suspend fun hasBadge(badgeId: String): Boolean

  @Query("SELECT COUNT(*) FROM lesson_progress WHERE isCompleted = 1")
  suspend fun getCompletedLessonCount(): Int

  @Insert(onConflict = OnConflictStrategy.IGNORE)
  suspend fun unlockBadge(badge: UnlockedBadgeEntity)

  @Query("DELETE FROM unlocked_badges")
  suspend fun clearUnlockedBadges()
}
