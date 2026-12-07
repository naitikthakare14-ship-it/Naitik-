package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.FinPathCurriculum
import com.example.data.curriculum.RoadmapPersonalizer
import com.example.data.local.LessonProgressEntity
import com.example.data.model.AgeGroup
import com.example.data.model.KnowledgeLevel
import com.example.data.model.LearningInterest
import com.example.data.model.RoadmapStatus
import com.example.data.model.StudentProfile
import com.example.data.model.VoiceLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `app name matches FinPath`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("FinPath", appName)
  }

  @Test
  fun `curriculum covers all 6 levels with valid quizzes and relations`() {
    assertEquals(6, FinPathCurriculum.levels.size)
    assertTrue(FinPathCurriculum.allLessons.size >= 30)

    FinPathCurriculum.allLessons.forEach { lesson ->
      assertTrue("Missing quiz in ${lesson.id}", lesson.quizQuestions.isNotEmpty())
      lesson.quizQuestions.forEach { q ->
        assertTrue(q.correctIndex in q.options.indices)
      }
      lesson.relatedLessonIds.forEach { relId ->
        assertTrue("Unknown related lesson $relId", FinPathCurriculum.getLessonById(relId) != null)
      }
    }
  }

  @Test
  fun `roadmap personalizer adapts based on age knowledge and revision needs`() {
    val youngBeginner =
      StudentProfile(
        onboardingCompleted = true,
        ageGroup = AgeGroup.TEENS_13_15,
        knowledgeLevel = KnowledgeLevel.BEGINNER,
        selectedInterests = setOf(LearningInterest.SAVING_MONEY),
        assessmentScore = 1,
      )
    val olderIntermediate =
      StudentProfile(
        onboardingCompleted = true,
        ageGroup = AgeGroup.TEENS_16_18,
        knowledgeLevel = KnowledgeLevel.INTERMEDIATE,
        selectedInterests = setOf(LearningInterest.INVESTING_CONCEPTS),
        assessmentScore = 6,
      )

    val youngRoadmap = RoadmapPersonalizer.buildRoadmap(youngBeginner, emptyMap())
    val olderRoadmap = RoadmapPersonalizer.buildRoadmap(olderIntermediate, emptyMap())

    val youngFirst = youngRoadmap.first { it.status == RoadmapStatus.LEARN_FIRST }
    val olderFirst = olderRoadmap.first { it.status == RoadmapStatus.LEARN_FIRST }

    assertNotEquals(youngFirst.lesson.id, olderFirst.lesson.id)
    assertEquals(1, youngFirst.lesson.levelNumber)
    assertTrue(olderFirst.lesson.levelNumber >= 4)

    // Verify failed quiz flags lesson as NEEDS_REVISION at the top
    val revisionMap =
      mapOf(
        "l3_online_safety" to
          LessonProgressEntity(
            lessonId = "l3_online_safety",
            isCompleted = true,
            bestQuizScore = 1,
            totalQuestions = 3,
            needsRevision = true,
          ),
      )
    val updatedRoadmap = RoadmapPersonalizer.buildRoadmap(youngBeginner, revisionMap)
    assertEquals(RoadmapStatus.NEEDS_REVISION, updatedRoadmap.first().status)
    assertEquals("l3_online_safety", updatedRoadmap.first().lesson.id)
  }

  @Test
  fun `voice languages include English Hindi and Marathi`() {
    val names = VoiceLanguage.entries.map { it.displayName }
    assertEquals(listOf("English", "Hindi", "Marathi"), names)
  }
}
