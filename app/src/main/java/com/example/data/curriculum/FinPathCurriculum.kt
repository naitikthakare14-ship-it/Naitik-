package com.example.data.curriculum

import com.example.data.model.AssessmentQuestion
import com.example.data.model.BadgeDefinition
import com.example.data.model.CurriculumLevel
import com.example.data.model.Lesson

object FinPathCurriculum {
  val levels: List<CurriculumLevel> =
    listOf(
      CurriculumLevel(
        number = 1,
        title = "Money Fundamentals",
        subtitle = "What money is, needs vs wants, saving & income",
        minAgeHint = 13,
      ),
      CurriculumLevel(
        number = 2,
        title = "Smart Money Management",
        subtitle = "Budgeting, pocket money, goals & emergency buffers",
        minAgeHint = 13,
      ),
      CurriculumLevel(
        number = 3,
        title = "Banking & Digital Finance",
        subtitle = "Banks, savings accounts, interest, UPI & online safety",
        minAgeHint = 13,
      ),
      CurriculumLevel(
        number = 4,
        title = "Personal Finance",
        subtitle = "Inflation, compound interest, loans, insurance & planning",
        minAgeHint = 14,
      ),
      CurriculumLevel(
        number = 5,
        title = "Understanding Investments",
        subtitle = "Shares, exchanges, mutual funds, bonds, IPOs, risk & grey market awareness",
        minAgeHint = 15,
      ),
      CurriculumLevel(
        number = 6,
        title = "Real-Life Financial Decisions",
        subtitle = "Scam detection, smart choices, ads & teen entrepreneurship",
        minAgeHint = 13,
      ),
    )

  val allLessons: List<Lesson> = levels1To3Lessons + levels4To6Lessons

  fun getLessonById(id: String): Lesson? = allLessons.firstOrNull { it.id == id }

  fun getLevel(number: Int): CurriculumLevel? = levels.firstOrNull { it.number == number }

  val assessmentQuestions: List<AssessmentQuestion> =
    listOf(
      AssessmentQuestion(
        id = "aq1",
        topicLabel = "Needs vs Wants",
        relatedLevel = 1,
        prompt = "You have ₹500 left this week. Which spending choice puts Needs first?",
        options =
          listOf(
            "Buying a ₹450 limited-edition phone case and walking 5 km without bus fare",
            "Refilling your ₹200 school bus pass first, then saving or planning for extras",
            "Spending all ₹500 on gaming skins right away",
          ),
        correctIndex = 1,
        explanation = "Covering transport and school essentials first keeps daily life secure.",
      ),
      AssessmentQuestion(
        id = "aq2",
        topicLabel = "Budgeting",
        relatedLevel = 2,
        prompt = "In a 50/30/20 student budget on ₹1,000 pocket money, how much is set aside for Savings?",
        options = listOf("₹100", "₹200", "₹500"),
        correctIndex = 1,
        explanation = "20% of ₹1,000 equals ₹200 dedicated to savings.",
      ),
      AssessmentQuestion(
        id = "aq3",
        topicLabel = "UPI Safety",
        relatedLevel = 3,
        prompt = "Someone buying your old textbook sends a QR code saying 'Scan & enter PIN to receive ₹300'. What should you do?",
        options =
          listOf(
            "Scan it and enter your PIN so ₹300 arrives",
            "Refuse—you NEVER enter a UPI PIN or scan a QR to receive money",
            "Enter PIN with ₹1 first to test",
          ),
        correctIndex = 1,
        explanation = "A UPI PIN only authorizes sending money out—never receiving.",
      ),
      AssessmentQuestion(
        id = "aq4",
        topicLabel = "Inflation",
        relatedLevel = 4,
        prompt = "If prices of snacks and books rise 6% in a year while cash sits in a box earning 0%, what happens?",
        options =
          listOf(
            "Your cash buys less than it did last year",
            "Your cash doubles in real value",
            "Prices stop rising",
          ),
        correctIndex = 0,
        explanation = "Inflation reduces the purchasing power of idle cash over time.",
      ),
      AssessmentQuestion(
        id = "aq5",
        topicLabel = "Risk & Investing",
        relatedLevel = 5,
        prompt = "An online ad promises '35% guaranteed monthly profit with ZERO risk'. What is true?",
        options =
          listOf(
            "Safe and normal for mutual funds",
            "Red flag! High return with zero risk is unrealistic and likely a scam",
            "Backed by SEBI",
          ),
        correctIndex = 1,
        explanation = "In real finance, higher potential returns always come with higher risk.",
      ),
      AssessmentQuestion(
        id = "aq6",
        topicLabel = "Scam Protection",
        relatedLevel = 6,
        prompt = "A 'part-time job' on Telegram asks you to pay ₹400 first to unlock ₹2,000 task rewards. What is this?",
        options =
          listOf(
            "A normal student internship",
            "An advance-fee / task scam—legitimate jobs don't ask you to pay first",
            "An RBI tax fee",
          ),
        correctIndex = 1,
        explanation = "Never pay money upfront to receive a job or prize.",
      ),
    )

  val badges: List<BadgeDefinition> =
    listOf(
      BadgeDefinition("badge_first_step", "First Step", "Completed your personalised onboarding & roadmap", 30),
      BadgeDefinition("badge_first_lesson", "Money Explorer", "Completed your very first FinPath lesson", 40),
      BadgeDefinition("badge_quiz_whiz", "Quiz Whiz", "Scored 100% on any lesson quiz", 60),
      BadgeDefinition("badge_upi_guardian", "UPI Guardian", "Mastered UPI & Online Payment Safety", 70),
      BadgeDefinition("badge_budget_boss", "Budget Boss", "Completed Budgeting & practiced the Budget Planner", 70),
      BadgeDefinition("badge_scam_spotter", "Scam Spotter", "Completed Identifying Financial Scams", 75),
      BadgeDefinition("badge_five_lessons", "Pathfinder", "Completed 5 lessons across your roadmap", 100),
      BadgeDefinition("badge_ten_lessons", "FinPath Scholar", "Completed 10+ lessons across multiple levels", 150),
    )
}
