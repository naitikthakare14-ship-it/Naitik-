package com.example.data.model

enum class AgeGroup(
  val label: String,
  val subtitle: String,
  val minAge: Int,
  val maxAge: Int,
  val isTeenTrack: Boolean = true,
) {
  TEENS_13_15(
    label = "13–15 years",
    subtitle = "Class 8–10 • Money, Budgeting & Digital Safety",
    minAge = 13,
    maxAge = 15,
  ),
  TEENS_16_18(
    label = "16–18 years",
    subtitle = "Class 11–12 • Banking, Personal Finance & Investing Basics",
    minAge = 16,
    maxAge = 18,
  ),
  COLLEGE_19_PLUS(
    label = "19+ College / Young Adult",
    subtitle = "Extended track • Full Personal Finance & Investing",
    minAge = 19,
    maxAge = 25,
    isTeenTrack = false,
  ),
}

enum class KnowledgeLevel(
  val label: String,
  val description: String,
  val rank: Int,
) {
  BEGINNER("Beginner", "I am just starting to learn how money and banks work", 1),
  BASIC("Basic", "I understand saving & UPI, and want to learn budgeting & interest", 2),
  INTERMEDIATE("Intermediate", "I know basics and want to explore inflation, shares & safety", 3),
}

enum class LearningInterest(
  val label: String,
  val shortLabel: String,
) {
  SAVING_MONEY("Saving money", "Saving"),
  BUDGETING("Budgeting", "Budgeting"),
  BANKING("Banking", "Banking"),
  DIGITAL_PAYMENTS_UPI("Digital payments and UPI safety", "UPI Safety"),
  PERSONAL_FINANCE("Personal finance", "Personal Finance"),
  INVESTING_CONCEPTS("Investing concepts", "Investing"),
  FINANCIAL_SECURITY("Financial security & scam safety", "Safety"),
  BUSINESS_ENTREPRENEURSHIP("Business and entrepreneurship basics", "Business"),
}

enum class DiagramType {
  MONEY_EVOLUTION,
  NEEDS_VS_WANTS,
  POCKET_MONEY_SPLIT,
  SAVING_GOAL_LADDER,
  BANK_INTEREST_FLOW,
  UPI_SAFETY_SHIELD,
  INFLATION_EROSION,
  COMPOUND_VS_SIMPLE,
  INVESTMENT_SPECTRUM,
  DIVERSIFICATION_BASKET,
  SCAM_RED_FLAGS,
  BUSINESS_PROFIT_FLOW,
}

data class VideoChapter(
  val timestamp: String,
  val title: String,
  val narration: String,
)

data class QuizQuestion(
  val id: String,
  val prompt: String,
  val options: List<String>,
  val correctIndex: Int,
  val explanation: String,
)

data class Lesson(
  val id: String,
  val levelNumber: Int,
  val orderInLevel: Int,
  val title: String,
  val subtitle: String,
  val estimatedMinutes: Int,
  val xpReward: Int,
  val minRecommendedAge: Int,
  val recommendedLevel: KnowledgeLevel,
  val interests: List<LearningInterest>,
  val summary: String,
  val coreConcept: String,
  val indianExampleTitle: String,
  val indianExampleBody: String,
  val diagramType: DiagramType,
  val videoWalkthroughTitle: String,
  val videoChapters: List<VideoChapter>,
  val readableNotes: List<String>,
  val keyTakeaways: List<String>,
  val safetyNote: String? = null,
  val relatedLessonIds: List<String> = emptyList(),
  val quizQuestions: List<QuizQuestion>,
)

data class CurriculumLevel(
  val number: Int,
  val title: String,
  val subtitle: String,
  val minAgeHint: Int,
)

data class AssessmentQuestion(
  val id: String,
  val topicLabel: String,
  val relatedLevel: Int,
  val prompt: String,
  val options: List<String>,
  val correctIndex: Int,
  val explanation: String,
)

data class BadgeDefinition(
  val id: String,
  val title: String,
  val description: String,
  val xpBonus: Int,
)

enum class RoadmapStatus {
  LEARN_FIRST,
  CURRENT,
  UP_NEXT,
  COMPLETED,
  NEEDS_REVISION,
  UPCOMING_AGE_LOCKED_PREVIEW,
}

data class RoadmapLessonItem(
  val lesson: Lesson,
  val status: RoadmapStatus,
  val personalReason: String,
  val bestScore: Int?,
  val totalQuestions: Int?,
  val priorityScore: Int,
)

enum class VoiceLanguage(
  val displayName: String,
  val nativeName: String,
  val languageTag: String,
  val sampleGreeting: String,
) {
  ENGLISH(
    displayName = "English",
    nativeName = "English (India)",
    languageTag = "en-IN",
    sampleGreeting =
      "Hello! Welcome to FinPath. Let us learn smart saving, budgeting, and safe UPI habits step by step.",
  ),
  HINDI(
    displayName = "Hindi",
    nativeName = "हिन्दी",
    languageTag = "hi-IN",
    sampleGreeting =
      "नमस्ते! फिनपाथ में आपका स्वागत है। आइए आज स्मार्ट बचत, बजट और सुरक्षित यूपीआई की आदतें सीखें।",
  ),
  MARATHI(
    displayName = "Marathi",
    nativeName = "मराठी",
    languageTag = "mr-IN",
    sampleGreeting =
      "नमस्कार! फिनपाथमध्ये तुमचे स्वागत आहे. चला आज स्मार्ट बचत, बजेट आणि सुरक्षित यूपीआय सवयी शिकूया.",
  ),
}

data class StudentProfile(
  val studentName: String = "",
  val onboardingCompleted: Boolean = false,
  val ageGroup: AgeGroup = AgeGroup.TEENS_13_15,
  val knowledgeLevel: KnowledgeLevel = KnowledgeLevel.BEGINNER,
  val selectedInterests: Set<LearningInterest> = setOf(LearningInterest.SAVING_MONEY, LearningInterest.DIGITAL_PAYMENTS_UPI),
  val parentalConsentConfirmed: Boolean = false,
  val assessmentScore: Int = 0,
  val assessmentTotal: Int = 6,
  val dailyGoalMinutes: Int = 10,
  val todayMinutesLearned: Int = 0,
  val streakDays: Int = 1,
  val totalXp: Int = 0,
  val lastActiveDayEpoch: Long = 0L,
  val voiceLanguage: VoiceLanguage = VoiceLanguage.ENGLISH,
)

enum class SpendingCategory(val label: String) {
  NEEDS("Needs"),
  WANTS("Wants"),
  SAVINGS("Savings"),
}
