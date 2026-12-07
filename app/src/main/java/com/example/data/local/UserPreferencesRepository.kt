package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AgeGroup
import com.example.data.model.KnowledgeLevel
import com.example.data.model.LearningInterest
import com.example.data.model.StudentProfile
import com.example.data.model.VoiceLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "finpath_prefs")

class UserPreferencesRepository(private val context: Context) {
  private object Keys {
    val STUDENT_NAME = stringPreferencesKey("student_name")
    val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
    val AGE_GROUP = stringPreferencesKey("age_group")
    val KNOWLEDGE_LEVEL = stringPreferencesKey("knowledge_level")
    val SELECTED_INTERESTS = stringSetPreferencesKey("selected_interests")
    val PARENTAL_CONSENT = booleanPreferencesKey("parental_consent")
    val ASSESSMENT_SCORE = intPreferencesKey("assessment_score")
    val ASSESSMENT_TOTAL = intPreferencesKey("assessment_total")
    val DAILY_GOAL_MINUTES = intPreferencesKey("daily_goal_minutes")
    val TODAY_MINUTES_LEARNED = intPreferencesKey("today_minutes_learned")
    val STREAK_DAYS = intPreferencesKey("streak_days")
    val TOTAL_XP = intPreferencesKey("total_xp")
    val LAST_ACTIVE_DAY = longPreferencesKey("last_active_day")
    val VOICE_LANGUAGE = stringPreferencesKey("voice_language")
  }

  val studentProfile: Flow<StudentProfile> =
    context.dataStore.data.map { prefs ->
      val ageGroup =
        prefs[Keys.AGE_GROUP]?.let { name -> AgeGroup.entries.firstOrNull { it.name == name } }
          ?: AgeGroup.TEENS_13_15
      val knowledgeLevel =
        prefs[Keys.KNOWLEDGE_LEVEL]?.let { name ->
          KnowledgeLevel.entries.firstOrNull { it.name == name }
        } ?: KnowledgeLevel.BEGINNER
      val interests =
        prefs[Keys.SELECTED_INTERESTS]
          ?.mapNotNull { name -> LearningInterest.entries.firstOrNull { it.name == name } }
          ?.toSet()
          ?.ifEmpty { setOf(LearningInterest.SAVING_MONEY, LearningInterest.DIGITAL_PAYMENTS_UPI) }
          ?: setOf(LearningInterest.SAVING_MONEY, LearningInterest.DIGITAL_PAYMENTS_UPI)

      val todayEpoch = System.currentTimeMillis() / 86_400_000L
      val storedDay = prefs[Keys.LAST_ACTIVE_DAY] ?: 0L
      val todayMinutes =
        if (storedDay == todayEpoch) prefs[Keys.TODAY_MINUTES_LEARNED] ?: 0 else 0

      val voiceLanguage =
        prefs[Keys.VOICE_LANGUAGE]?.let { name ->
          VoiceLanguage.entries.firstOrNull { it.name == name }
        } ?: VoiceLanguage.ENGLISH

      StudentProfile(
        studentName = prefs[Keys.STUDENT_NAME].orEmpty(),
        onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
        ageGroup = ageGroup,
        knowledgeLevel = knowledgeLevel,
        selectedInterests = interests,
        parentalConsentConfirmed = prefs[Keys.PARENTAL_CONSENT] ?: false,
        assessmentScore = prefs[Keys.ASSESSMENT_SCORE] ?: 0,
        assessmentTotal = prefs[Keys.ASSESSMENT_TOTAL] ?: 6,
        dailyGoalMinutes = prefs[Keys.DAILY_GOAL_MINUTES] ?: 10,
        todayMinutesLearned = todayMinutes,
        streakDays = prefs[Keys.STREAK_DAYS] ?: 1,
        totalXp = prefs[Keys.TOTAL_XP] ?: 0,
        lastActiveDayEpoch = storedDay,
        voiceLanguage = voiceLanguage,
      )
    }

  suspend fun saveOnboardingResult(
    studentName: String,
    ageGroup: AgeGroup,
    knowledgeLevel: KnowledgeLevel,
    interests: Set<LearningInterest>,
    parentalConsentConfirmed: Boolean,
    assessmentScore: Int,
    assessmentTotal: Int,
    initialXp: Int,
  ) {
    val todayEpoch = System.currentTimeMillis() / 86_400_000L
    context.dataStore.edit { prefs ->
      prefs[Keys.STUDENT_NAME] = studentName.trim().take(24)
      prefs[Keys.ONBOARDING_COMPLETED] = true
      prefs[Keys.AGE_GROUP] = ageGroup.name
      prefs[Keys.KNOWLEDGE_LEVEL] = knowledgeLevel.name
      prefs[Keys.SELECTED_INTERESTS] = interests.map { it.name }.toSet()
      prefs[Keys.PARENTAL_CONSENT] = parentalConsentConfirmed
      prefs[Keys.ASSESSMENT_SCORE] = assessmentScore
      prefs[Keys.ASSESSMENT_TOTAL] = assessmentTotal
      prefs[Keys.TOTAL_XP] = initialXp
      prefs[Keys.STREAK_DAYS] = 1
      prefs[Keys.TODAY_MINUTES_LEARNED] = 3
      prefs[Keys.LAST_ACTIVE_DAY] = todayEpoch
    }
  }

  suspend fun updatePreferences(
    ageGroup: AgeGroup,
    knowledgeLevel: KnowledgeLevel,
    interests: Set<LearningInterest>,
    dailyGoalMinutes: Int,
  ) {
    context.dataStore.edit { prefs ->
      prefs[Keys.AGE_GROUP] = ageGroup.name
      prefs[Keys.KNOWLEDGE_LEVEL] = knowledgeLevel.name
      prefs[Keys.SELECTED_INTERESTS] = interests.map { it.name }.toSet()
      prefs[Keys.DAILY_GOAL_MINUTES] = dailyGoalMinutes
    }
  }

  suspend fun recordStudyActivity(xpEarned: Int, minutesEarned: Int) {
    val todayEpoch = System.currentTimeMillis() / 86_400_000L
    context.dataStore.edit { prefs ->
      val currentXp = prefs[Keys.TOTAL_XP] ?: 0
      val lastDay = prefs[Keys.LAST_ACTIVE_DAY] ?: 0L
      val currentStreak = prefs[Keys.STREAK_DAYS] ?: 1
      val currentTodayMinutes =
        if (lastDay == todayEpoch) prefs[Keys.TODAY_MINUTES_LEARNED] ?: 0 else 0

      val updatedStreak =
        when {
          lastDay == 0L -> 1
          lastDay == todayEpoch -> currentStreak
          lastDay == todayEpoch - 1L -> currentStreak + 1
          else -> 1
        }

      prefs[Keys.TOTAL_XP] = currentXp + xpEarned
      prefs[Keys.STREAK_DAYS] = updatedStreak
      prefs[Keys.TODAY_MINUTES_LEARNED] = currentTodayMinutes + minutesEarned
      prefs[Keys.LAST_ACTIVE_DAY] = todayEpoch
    }
  }

  suspend fun updateVoiceLanguage(voiceLanguage: VoiceLanguage) {
    context.dataStore.edit { prefs ->
      prefs[Keys.VOICE_LANGUAGE] = voiceLanguage.name
    }
  }

  suspend fun resetAll() {
    context.dataStore.edit { it.clear() }
  }
}
