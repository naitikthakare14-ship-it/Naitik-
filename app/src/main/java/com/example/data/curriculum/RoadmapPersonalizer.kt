package com.example.data.curriculum

import com.example.data.local.LessonProgressEntity
import com.example.data.model.AgeGroup
import com.example.data.model.KnowledgeLevel
import com.example.data.model.LearningInterest
import com.example.data.model.Lesson
import com.example.data.model.RoadmapLessonItem
import com.example.data.model.RoadmapStatus
import com.example.data.model.StudentProfile

object RoadmapPersonalizer {

  fun buildRoadmap(
    profile: StudentProfile,
    progressMap: Map<String, LessonProgressEntity>,
  ): List<RoadmapLessonItem> {
    val effectiveLevel =
      when {
        profile.assessmentScore >= 5 && profile.knowledgeLevel == KnowledgeLevel.BEGINNER ->
          KnowledgeLevel.BASIC
        profile.assessmentScore <= 2 && profile.knowledgeLevel == KnowledgeLevel.INTERMEDIATE ->
          KnowledgeLevel.BASIC
        else -> profile.knowledgeLevel
      }

    val studentMaxAge = profile.ageGroup.maxAge

    // Score each lesson based on age + knowledge level + assessment + chosen interests
    val scored =
      FinPathCurriculum.allLessons.map { lesson ->
        val progress = progressMap[lesson.id]
        val isCompleted = progress?.isCompleted == true
        val needsRevision = progress?.needsRevision == true
        val interestMatches = lesson.interests.count { it in profile.selectedInterests }

        val ageFit =
          when {
            studentMaxAge >= lesson.minRecommendedAge -> 0
            else -> -40 // younger than recommended age -> preview later
          }

        val levelFit =
          when {
            effectiveLevel == KnowledgeLevel.BEGINNER ->
              when (lesson.levelNumber) {
                1, 2 -> 40
                3 -> 28
                6 -> 15
                4 -> 5
                else -> -15
              }
            effectiveLevel == KnowledgeLevel.BASIC ->
              when (lesson.levelNumber) {
                2, 3 -> 40
                4, 6 -> 28
                1 -> 12
                else -> 10
              }
            else -> // INTERMEDIATE
              when (lesson.levelNumber) {
                4, 5 -> 42
                6 -> 32
                3 -> 22
                2 -> 12
                else -> 5
              }
          }

        val safetyBoost =
          if (
            LearningInterest.DIGITAL_PAYMENTS_UPI in profile.selectedInterests &&
              lesson.id in setOf("l3_upi_digital", "l3_online_safety", "l6_financial_scams")
          ) {
            24
          } else {
            0
          }

        val priority =
          levelFit + (interestMatches * 18) + safetyBoost + ageFit - (lesson.levelNumber * 2) -
            lesson.orderInLevel

        val reason =
          buildReason(
            lesson = lesson,
            ageGroup = profile.ageGroup,
            effectiveLevel = effectiveLevel,
            interests = profile.selectedInterests,
            needsRevision = needsRevision,
            isCompleted = isCompleted,
          )

        Triple(lesson, priority, reason)
      }

    // Determine dynamic sequence for uncompleted lessons
    val uncompletedReady =
      scored
        .filter { (lesson, _, _) ->
          val prog = progressMap[lesson.id]
          prog?.isCompleted != true && studentMaxAge >= lesson.minRecommendedAge
        }
        .sortedWith(
          compareByDescending<Triple<Lesson, Int, String>> { it.second }
            .thenBy { it.first.levelNumber }
            .thenBy { it.first.orderInLevel },
        )

    val learnFirstId =
      if (progressMap.values.none { it.isCompleted }) uncompletedReady.firstOrNull()?.first?.id else null
    val currentId =
      if (learnFirstId == null) uncompletedReady.firstOrNull()?.first?.id else null
    val upNextIds = uncompletedReady.drop(1).take(3).map { it.first.id }.toSet()

    return scored
      .map { (lesson, priority, reason) ->
        val prog = progressMap[lesson.id]
        val isCompleted = prog?.isCompleted == true
        val needsRevision = prog?.needsRevision == true
        val ageLockedPreview = studentMaxAge < lesson.minRecommendedAge && !isCompleted

        val status =
          when {
            needsRevision -> RoadmapStatus.NEEDS_REVISION
            isCompleted -> RoadmapStatus.COMPLETED
            lesson.id == learnFirstId -> RoadmapStatus.LEARN_FIRST
            lesson.id == currentId -> RoadmapStatus.CURRENT
            lesson.id in upNextIds -> RoadmapStatus.UP_NEXT
            ageLockedPreview -> RoadmapStatus.UPCOMING_AGE_LOCKED_PREVIEW
            else -> RoadmapStatus.UP_NEXT
          }

        RoadmapLessonItem(
          lesson = lesson,
          status = status,
          personalReason = reason,
          bestScore = prog?.bestQuizScore,
          totalQuestions = prog?.totalQuestions?.takeIf { it > 0 },
          priorityScore = priority,
        )
      }
      .sortedWith(
        compareBy<RoadmapLessonItem> { statusSortRank(it.status) }
          .thenByDescending { it.priorityScore }
          .thenBy { it.lesson.levelNumber }
          .thenBy { it.lesson.orderInLevel },
      )
  }

  private fun statusSortRank(status: RoadmapStatus): Int =
    when (status) {
      RoadmapStatus.NEEDS_REVISION -> 0
      RoadmapStatus.LEARN_FIRST -> 1
      RoadmapStatus.CURRENT -> 2
      RoadmapStatus.UP_NEXT -> 3
      RoadmapStatus.UPCOMING_AGE_LOCKED_PREVIEW -> 4
      RoadmapStatus.COMPLETED -> 5
    }

  private fun buildReason(
    lesson: Lesson,
    ageGroup: AgeGroup,
    effectiveLevel: KnowledgeLevel,
    interests: Set<LearningInterest>,
    needsRevision: Boolean,
    isCompleted: Boolean,
  ): String {
    if (needsRevision) {
      return "Recommended for revision based on your last quiz score."
    }
    if (isCompleted) {
      return "Completed! Revisit notes or retake quiz anytime to stay sharp."
    }
    if (ageGroup.maxAge < lesson.minRecommendedAge) {
      return "Age ${lesson.minRecommendedAge}+ recommended—unlocked early as an optional preview."
    }
    val matchedInterest = lesson.interests.firstOrNull { it in interests }
    return when {
      matchedInterest != null && lesson.levelNumber <= 3 ->
        "Matches your '${matchedInterest.shortLabel}' goal for ${ageGroup.label}."
      matchedInterest != null ->
        "Tailored for your '${matchedInterest.shortLabel}' interest at ${effectiveLevel.label} pace."
      effectiveLevel == KnowledgeLevel.BEGINNER && lesson.levelNumber == 1 ->
        "Essential foundation before moving to digital banking & budgeting."
      else -> "Next building block in Level ${lesson.levelNumber} for ${ageGroup.label}."
    }
  }
}
