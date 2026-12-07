package com.example.data

import com.example.data.curriculum.FinPathCurriculum
import com.example.data.curriculum.RoadmapPersonalizer
import com.example.data.local.FinPathDao
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.SpendingEntryEntity
import com.example.data.local.UnlockedBadgeEntity
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.AgeGroup
import com.example.data.model.KnowledgeLevel
import com.example.data.model.LearningInterest
import com.example.data.model.RoadmapLessonItem
import com.example.data.model.SpendingCategory
import com.example.data.model.StudentProfile
import com.example.data.model.VoiceLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

data class FinPathSnapshot(
  val profile: StudentProfile,
  val roadmap: List<RoadmapLessonItem>,
  val progressMap: Map<String, LessonProgressEntity>,
  val quizAttempts: List<QuizAttemptEntity>,
  val unlockedBadgeIds: Set<String>,
  val spendingEntries: List<SpendingEntryEntity>,
)

class FinPathRepository(
  private val dao: FinPathDao,
  private val prefs: UserPreferencesRepository,
) {
  val snapshot: Flow<FinPathSnapshot> =
    combine(
      prefs.studentProfile,
      dao.observeAllLessonProgress(),
      dao.observeAllQuizAttempts(),
      dao.observeUnlockedBadges(),
      dao.observeSpendingEntries(),
    ) { profile, progressList, attempts, badges, spending ->
      val progressMap = progressList.associateBy { it.lessonId }
      val roadmap = RoadmapPersonalizer.buildRoadmap(profile, progressMap)
      FinPathSnapshot(
        profile = profile,
        roadmap = roadmap,
        progressMap = progressMap,
        quizAttempts = attempts,
        unlockedBadgeIds = badges.map { it.badgeId }.toSet(),
        spendingEntries = spending,
      )
    }

  suspend fun ensureSampleSpendingSeeded() {
    if (dao.getSpendingCount() == 0) {
      dao.insertSpendingEntries(
        listOf(
          SpendingEntryEntity(
            title = "School Bus / Metro Pass",
            amountInr = 350,
            category = SpendingCategory.NEEDS.name,
            dateLabel = "Mon",
            isSample = true,
          ),
          SpendingEntryEntity(
            title = "NCERT Practice Workbook",
            amountInr = 180,
            category = SpendingCategory.NEEDS.name,
            dateLabel = "Tue",
            isSample = true,
          ),
          SpendingEntryEntity(
            title = "Canteen Samosa & Juice",
            amountInr = 75,
            category = SpendingCategory.WANTS.name,
            dateLabel = "Wed",
            isSample = true,
          ),
          SpendingEntryEntity(
            title = "Emergency Piggy Bank Transfer",
            amountInr = 250,
            category = SpendingCategory.SAVINGS.name,
            dateLabel = "Thu",
            isSample = true,
          ),
        ),
      )
    }
  }

  suspend fun completeOnboarding(
    studentName: String,
    ageGroup: AgeGroup,
    knowledgeLevel: KnowledgeLevel,
    interests: Set<LearningInterest>,
    parentalConsentConfirmed: Boolean,
    assessmentScore: Int,
    assessmentTotal: Int,
  ) {
    val startingXp = 30 + (assessmentScore * 10)
    prefs.saveOnboardingResult(
      studentName = studentName,
      ageGroup = ageGroup,
      knowledgeLevel = knowledgeLevel,
      interests = interests,
      parentalConsentConfirmed = parentalConsentConfirmed,
      assessmentScore = assessmentScore,
      assessmentTotal = assessmentTotal,
      initialXp = startingXp,
    )
    dao.unlockBadge(UnlockedBadgeEntity("badge_first_step"))
    ensureSampleSpendingSeeded()
  }

  suspend fun updateProfilePreferences(
    ageGroup: AgeGroup,
    knowledgeLevel: KnowledgeLevel,
    interests: Set<LearningInterest>,
    dailyGoalMinutes: Int,
  ) {
    prefs.updatePreferences(ageGroup, knowledgeLevel, interests, dailyGoalMinutes)
  }

  suspend fun updateVoiceLanguage(voiceLanguage: VoiceLanguage) {
    prefs.updateVoiceLanguage(voiceLanguage)
  }

  suspend fun markLessonStudied(lessonId: String) {
    val lesson = FinPathCurriculum.getLessonById(lessonId) ?: return
    val existing = dao.getLessonProgressOnce(lessonId)
    val wasCompleted = existing?.isCompleted == true

    dao.upsertLessonProgress(
      LessonProgressEntity(
        lessonId = lessonId,
        isCompleted = true,
        bestQuizScore = existing?.bestQuizScore ?: 0,
        totalQuestions = existing?.totalQuestions ?: lesson.quizQuestions.size,
        needsRevision = existing?.needsRevision ?: false,
        notesBookmarked = existing?.notesBookmarked ?: false,
        lastStudiedAt = System.currentTimeMillis(),
      ),
    )

    if (!wasCompleted) {
      prefs.recordStudyActivity(xpEarned = lesson.xpReward, minutesEarned = lesson.estimatedMinutes)
      checkAndUnlockLessonBadges()
    } else {
      prefs.recordStudyActivity(xpEarned = 5, minutesEarned = 2)
    }
  }

  suspend fun toggleNoteBookmark(lessonId: String) {
    val existing = dao.getLessonProgressOnce(lessonId)
    dao.upsertLessonProgress(
      (existing ?: LessonProgressEntity(lessonId = lessonId)).copy(
        notesBookmarked = !(existing?.notesBookmarked ?: false),
      ),
    )
  }

  suspend fun submitQuizAttempt(lessonId: String, score: Int, totalQuestions: Int) {
    val lesson = FinPathCurriculum.getLessonById(lessonId) ?: return
    val existing = dao.getLessonProgressOnce(lessonId)
    val passed = totalQuestions > 0 && (score.toFloat() / totalQuestions) >= 0.67f
    val bestScore = maxOf(existing?.bestQuizScore ?: 0, score)

    dao.insertQuizAttempt(
      QuizAttemptEntity(
        lessonId = lessonId,
        score = score,
        totalQuestions = totalQuestions,
      ),
    )

    dao.upsertLessonProgress(
      LessonProgressEntity(
        lessonId = lessonId,
        isCompleted = true,
        bestQuizScore = bestScore,
        totalQuestions = totalQuestions,
        needsRevision = !passed,
        notesBookmarked = existing?.notesBookmarked ?: false,
        lastStudiedAt = System.currentTimeMillis(),
      ),
    )

    val xpBonus = if (score == totalQuestions) 35 else if (passed) 20 else 10
    prefs.recordStudyActivity(xpEarned = xpBonus, minutesEarned = 3)

    if (score == totalQuestions) {
      unlockBadgeWithXp("badge_quiz_whiz", 60)
    }
    if (lesson.id in setOf("l3_upi_digital", "l3_online_safety") && passed) {
      val safetyDone =
        dao.getLessonProgressOnce("l3_upi_digital")?.isCompleted == true &&
          dao.getLessonProgressOnce("l3_online_safety")?.isCompleted == true
      if (safetyDone) unlockBadgeWithXp("badge_upi_guardian", 70)
    }
    if (lesson.id == "l6_financial_scams" && passed) {
      unlockBadgeWithXp("badge_scam_spotter", 75)
    }
    checkAndUnlockLessonBadges()
  }

  suspend fun addSpendingEntry(title: String, amountInr: Int, category: SpendingCategory) {
    if (title.isBlank() || amountInr <= 0) return
    dao.insertSpendingEntry(
      SpendingEntryEntity(
        title = title.trim().take(40),
        amountInr = amountInr,
        category = category.name,
        dateLabel = "Today",
        isSample = false,
      ),
    )
  }

  suspend fun deleteSpendingEntry(id: Int) {
    dao.deleteSpendingEntryById(id)
  }

  suspend fun unlockBudgetBadgeIfEligible() {
    val budgetDone = dao.getLessonProgressOnce("l2_budgeting")?.isCompleted == true
    if (budgetDone) {
      unlockBadgeWithXp("badge_budget_boss", 70)
    }
  }

  suspend fun resetProgress() {
    dao.clearLessonProgress()
    dao.clearQuizAttempts()
    dao.clearUnlockedBadges()
    dao.clearSpendingEntries()
    prefs.resetAll()
    ensureSampleSpendingSeeded()
  }

  private suspend fun checkAndUnlockLessonBadges() {
    val completedCount = dao.getCompletedLessonCount()
    if (completedCount >= 1) {
      unlockBadgeWithXp("badge_first_lesson", 40)
    }
    if (completedCount >= 5) {
      unlockBadgeWithXp("badge_five_lessons", 100)
    }
    if (completedCount >= 10) {
      unlockBadgeWithXp("badge_ten_lessons", 150)
    }
  }

  private suspend fun unlockBadgeWithXp(badgeId: String, xpBonus: Int) {
    if (!dao.hasBadge(badgeId)) {
      dao.unlockBadge(UnlockedBadgeEntity(badgeId))
      if (xpBonus > 0) {
        prefs.recordStudyActivity(xpBonus, 0)
      }
    }
  }
}
