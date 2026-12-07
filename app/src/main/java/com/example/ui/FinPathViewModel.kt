package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FinPathRepository
import com.example.data.FinPathSnapshot
import com.example.data.curriculum.FinPathCurriculum
import com.example.data.local.FinPathDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.AgeGroup
import com.example.data.model.KnowledgeLevel
import com.example.data.model.LearningInterest
import com.example.data.model.RoadmapLessonItem
import com.example.data.model.RoadmapStatus
import com.example.data.model.SpendingCategory
import com.example.data.model.VoiceLanguage
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DashboardMetrics(
  val completedLessonsCount: Int,
  val totalLessonsCount: Int,
  val roadmapCompletionPercent: Int,
  val learnerLevelNumber: Int,
  val learnerLevelTitle: String,
  val xpIntoCurrentLevel: Int,
  val xpNeededForNextLevel: Int,
  val quizAccuracyPercent: Int?,
  val topicsUnderstoodCount: Int,
  val topicsNeedingRevisionCount: Int,
  val recommendedNext: RoadmapLessonItem?,
)

sealed interface FinPathUiState {
  data object Loading : FinPathUiState
  data object Onboarding : FinPathUiState
  data class Ready(
    val snapshot: FinPathSnapshot,
    val metrics: DashboardMetrics,
  ) : FinPathUiState
}

class FinPathViewModel(application: Application) : AndroidViewModel(application) {
  private val repository: FinPathRepository

  init {
    val dao = FinPathDatabase.getInstance(application).finPathDao()
    val prefs = UserPreferencesRepository(application)
    repository = FinPathRepository(dao, prefs)
    viewModelScope.launch { repository.ensureSampleSpendingSeeded() }
  }

  val uiState: StateFlow<FinPathUiState> =
    repository.snapshot
      .map { snap ->
        if (!snap.profile.onboardingCompleted) {
          FinPathUiState.Onboarding
        } else {
          FinPathUiState.Ready(snapshot = snap, metrics = computeMetrics(snap))
        }
      }
      .catch { emit(FinPathUiState.Onboarding) }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = FinPathUiState.Loading,
      )

  fun completeOnboarding(
    studentName: String,
    ageGroup: AgeGroup,
    knowledgeLevel: KnowledgeLevel,
    interests: Set<LearningInterest>,
    parentalConsentConfirmed: Boolean,
    assessmentScore: Int,
    assessmentTotal: Int,
  ) {
    viewModelScope.launch {
      repository.completeOnboarding(
        studentName = studentName,
        ageGroup = ageGroup,
        knowledgeLevel = knowledgeLevel,
        interests = interests,
        parentalConsentConfirmed = parentalConsentConfirmed,
        assessmentScore = assessmentScore,
        assessmentTotal = assessmentTotal,
      )
    }
  }

  fun markLessonStudied(lessonId: String) {
    viewModelScope.launch { repository.markLessonStudied(lessonId) }
  }

  fun toggleNoteBookmark(lessonId: String) {
    viewModelScope.launch { repository.toggleNoteBookmark(lessonId) }
  }

  fun submitQuizAttempt(lessonId: String, score: Int, totalQuestions: Int) {
    viewModelScope.launch { repository.submitQuizAttempt(lessonId, score, totalQuestions) }
  }

  fun addSpendingEntry(title: String, amountInr: Int, category: SpendingCategory) {
    viewModelScope.launch { repository.addSpendingEntry(title, amountInr, category) }
  }

  fun deleteSpendingEntry(id: Int) {
    viewModelScope.launch { repository.deleteSpendingEntry(id) }
  }

  fun notifyBudgetToolUsed() {
    viewModelScope.launch { repository.unlockBudgetBadgeIfEligible() }
  }

  fun updatePreferences(
    ageGroup: AgeGroup,
    knowledgeLevel: KnowledgeLevel,
    interests: Set<LearningInterest>,
    dailyGoalMinutes: Int,
  ) {
    viewModelScope.launch {
      repository.updateProfilePreferences(ageGroup, knowledgeLevel, interests, dailyGoalMinutes)
    }
  }

  fun updateVoiceLanguage(voiceLanguage: VoiceLanguage) {
    viewModelScope.launch { repository.updateVoiceLanguage(voiceLanguage) }
  }

  fun resetAllProgress() {
    viewModelScope.launch { repository.resetProgress() }
  }

  private fun computeMetrics(snapshot: FinPathSnapshot): DashboardMetrics {
    val totalLessons = FinPathCurriculum.allLessons.size
    val completedCount = snapshot.progressMap.values.count { it.isCompleted }
    val completionPercent =
      if (totalLessons > 0) ((completedCount * 100f) / totalLessons).toInt() else 0

    val xp = snapshot.profile.totalXp
    val levelNum = (xp / 150) + 1
    val levelTitle =
      when (levelNum) {
        1 -> "Curious Saver"
        2 -> "Money Explorer"
        3 -> "Budget Builder"
        4 -> "UPI Guardian"
        5 -> "Finance Pathfinder"
        else -> "Wealth Strategist"
      }

    val attempts = snapshot.quizAttempts
    val accuracyPercent =
      if (attempts.isNotEmpty()) {
        val totalCorrect = attempts.sumOf { it.score }
        val totalQs = attempts.sumOf { it.totalQuestions }.coerceAtLeast(1)
        ((totalCorrect * 100f) / totalQs).toInt()
      } else {
        null
      }

    val revisionCount = snapshot.roadmap.count { it.status == RoadmapStatus.NEEDS_REVISION }
    val understoodCount =
      snapshot.progressMap.values.count {
        it.isCompleted && !it.needsRevision && it.totalQuestions > 0 &&
          (it.bestQuizScore.toFloat() / it.totalQuestions) >= 0.67f
      }

    val recommended =
      snapshot.roadmap.firstOrNull {
        it.status == RoadmapStatus.NEEDS_REVISION ||
          it.status == RoadmapStatus.LEARN_FIRST ||
          it.status == RoadmapStatus.CURRENT
      } ?: snapshot.roadmap.firstOrNull { it.status == RoadmapStatus.UP_NEXT }
        ?: snapshot.roadmap.firstOrNull()

    return DashboardMetrics(
      completedLessonsCount = completedCount,
      totalLessonsCount = totalLessons,
      roadmapCompletionPercent = completionPercent,
      learnerLevelNumber = levelNum,
      learnerLevelTitle = levelTitle,
      xpIntoCurrentLevel = xp % 150,
      xpNeededForNextLevel = 150,
      quizAccuracyPercent = accuracyPercent,
      topicsUnderstoodCount = understoodCount,
      topicsNeedingRevisionCount = revisionCount,
      recommendedNext = recommended,
    )
  }
}
