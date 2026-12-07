package com.example.ui.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.FinPathCurriculum
import com.example.data.model.AgeGroup
import com.example.data.model.KnowledgeLevel
import com.example.data.model.LearningInterest
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
  onFinishOnboarding: (
    studentName: String,
    ageGroup: AgeGroup,
    knowledgeLevel: KnowledgeLevel,
    interests: Set<LearningInterest>,
    parentalConsentConfirmed: Boolean,
    assessmentScore: Int,
    assessmentTotal: Int,
  ) -> Unit,
) {
  var step by rememberSaveable { mutableIntStateOf(0) }
  var studentName by rememberSaveable { mutableStateOf("") }
  var ageGroup by rememberSaveable { mutableStateOf(AgeGroup.TEENS_13_15) }
  var parentalConsent by rememberSaveable { mutableStateOf(false) }
  var knowledgeLevel by rememberSaveable { mutableStateOf(KnowledgeLevel.BEGINNER) }
  var selectedInterests by remember {
    mutableStateOf(setOf(LearningInterest.SAVING_MONEY, LearningInterest.DIGITAL_PAYMENTS_UPI))
  }

  val assessmentQuestions = FinPathCurriculum.assessmentQuestions
  var quizIndex by rememberSaveable { mutableIntStateOf(0) }
  var selectedOption by rememberSaveable { mutableStateOf<Int?>(null) }
  var assessmentScore by rememberSaveable { mutableIntStateOf(0) }

  Scaffold(
    containerColor = MaterialTheme.colorScheme.background,
  ) { innerPadding ->
    Box(
      modifier = Modifier.fillMaxSize().padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .widthIn(max = 600.dp)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
      ) {
        if (step > 0) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            IconButton(
              onClick = {
                if (step == 3 && quizIndex > 0) {
                  quizIndex -= 1
                  selectedOption = null
                } else {
                  step -= 1
                }
              },
              modifier = Modifier.testTag("onboarding_back_button"),
            ) {
              Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            LinearProgressIndicator(
              progress = { step / 4f },
              modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(8.dp)),
            )
            Text(
              text = "Step $step of 4",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Spacer(Modifier.height(16.dp))
        }

        AnimatedContent(targetState = step, label = "onboarding_step") { currentStep ->
          when (currentStep) {
            0 -> {
              Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Image(
                  painter = painterResource(R.drawable.img_welcome_hero),
                  contentDescription = "Indian student learning personal finance with FinPath",
                  modifier =
                    Modifier.fillMaxWidth()
                      .height(172.dp)
                      .clip(RoundedCornerShape(24.dp)),
                  contentScale = ContentScale.Crop,
                )

                Surface(
                  color = MaterialTheme.colorScheme.primaryContainer,
                  shape = RoundedCornerShape(50),
                ) {
                  Text(
                    text = "FinPath • For Indian Students (13–18)",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                  )
                }

                Text(
                  text = "Learn what you need to know about money, step by step.",
                  style = MaterialTheme.typography.headlineMedium,
                  color = MaterialTheme.colorScheme.onBackground,
                )

                Text(
                  text =
                    "A personalised money learning platform tailored to your age, knowledge level, and progress—covering Indian banking, UPI safety, budgeting, and investing concepts.",
                  style = MaterialTheme.typography.bodyLarge,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                FeatureBullet(
                  icon = Icons.Rounded.AutoGraph,
                  title = "Personalised Roadmap",
                  body = "Know what to learn first, what's next, and why—never a random video dump.",
                )
                FeatureBullet(
                  icon = Icons.Rounded.School,
                  title = "Interactive Lessons & Calculators",
                  body = "Everyday ₹ examples, mini quizzes, compound interest tools, and budget planners.",
                )
                FeatureBullet(
                  icon = Icons.Rounded.Security,
                  title = "Safe & Private for Teens",
                  body = "Zero real-money trades, zero bank numbers or UPI PINs requested, ever.",
                )

                Spacer(Modifier.height(8.dp))
                Button(
                  onClick = { step = 1 },
                  modifier = Modifier.fillMaxWidth().height(54.dp).testTag("welcome_start_button"),
                  shape = RoundedCornerShape(16.dp),
                ) {
                  Text("Build My Personalised Path", style = MaterialTheme.typography.labelLarge)
                  Spacer(Modifier.size(8.dp))
                  Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                }
              }
            }

            1 -> {
              Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(
                  text = "Tell us about your stage",
                  style = MaterialTheme.typography.headlineSmall,
                )
                Text(
                  text =
                    "We keep your profile minimal—no phone numbers, bank accounts, or sensitive details.",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                OutlinedTextField(
                  value = studentName,
                  onValueChange = { studentName = it },
                  label = { Text("First name or nickname (optional)") },
                  placeholder = { Text("e.g., Aarav or Diya") },
                  singleLine = true,
                  modifier = Modifier.fillMaxWidth().testTag("onboarding_name_input"),
                  shape = RoundedCornerShape(14.dp),
                )

                Text(
                  text = "Select your age group",
                  style = MaterialTheme.typography.titleMedium,
                )

                AgeGroup.entries.forEach { group ->
                  val selected = ageGroup == group
                  Card(
                    onClick = { ageGroup = group },
                    modifier =
                      Modifier.fillMaxWidth().testTag("age_group_${group.name.lowercase()}"),
                    shape = RoundedCornerShape(18.dp),
                    colors =
                      CardDefaults.cardColors(
                        containerColor =
                          if (selected) MaterialTheme.colorScheme.primaryContainer
                          else MaterialTheme.colorScheme.surface,
                      ),
                    border =
                      BorderStroke(
                        width = if (selected) 2.dp else 1.dp,
                        color =
                          if (selected) MaterialTheme.colorScheme.primary
                          else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                      ),
                  ) {
                    Row(
                      modifier = Modifier.padding(16.dp),
                      verticalAlignment = Alignment.CenterVertically,
                    ) {
                      Column(modifier = Modifier.weight(1f)) {
                        Text(group.label, style = MaterialTheme.typography.titleMedium)
                        Text(
                          group.subtitle,
                          style = MaterialTheme.typography.bodySmall,
                          color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                      }
                      if (selected) {
                        Icon(
                          Icons.Rounded.CheckCircle,
                          contentDescription = "Selected",
                          tint = MaterialTheme.colorScheme.primary,
                        )
                      }
                    }
                  }
                }

                if (ageGroup.isTeenTrack) {
                  Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(16.dp),
                  ) {
                    Row(
                      modifier =
                        Modifier.fillMaxWidth()
                          .padding(horizontal = 12.dp, vertical = 10.dp),
                      verticalAlignment = Alignment.CenterVertically,
                    ) {
                      Checkbox(
                        checked = parentalConsent,
                        onCheckedChange = { parentalConsent = it },
                        modifier = Modifier.testTag("parental_consent_checkbox"),
                      )
                      Text(
                        text =
                          "I am aged 13–18 and using FinPath for educational learning with my parent or guardian's awareness.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                      )
                    }
                  }
                }

                Button(
                  onClick = { step = 2 },
                  enabled = !ageGroup.isTeenTrack || parentalConsent,
                  modifier =
                    Modifier.fillMaxWidth().height(54.dp).testTag("onboarding_step1_next"),
                  shape = RoundedCornerShape(16.dp),
                ) {
                  Text("Continue")
                }
              }
            }

            2 -> {
              Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(
                  text = "Your starting level & goals",
                  style = MaterialTheme.typography.headlineSmall,
                )
                Text(
                  text = "How familiar are you with money concepts right now?",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                KnowledgeLevel.entries.forEach { level ->
                  val selected = knowledgeLevel == level
                  Card(
                    onClick = { knowledgeLevel = level },
                    modifier =
                      Modifier.fillMaxWidth().testTag("knowledge_level_${level.name.lowercase()}"),
                    shape = RoundedCornerShape(16.dp),
                    colors =
                      CardDefaults.cardColors(
                        containerColor =
                          if (selected) MaterialTheme.colorScheme.primaryContainer
                          else MaterialTheme.colorScheme.surface,
                      ),
                    border =
                      BorderStroke(
                        if (selected) 2.dp else 1.dp,
                        if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                      ),
                  ) {
                    Row(
                      modifier = Modifier.padding(16.dp),
                      verticalAlignment = Alignment.CenterVertically,
                    ) {
                      Column(modifier = Modifier.weight(1f)) {
                        Text(level.label, style = MaterialTheme.typography.titleMedium)
                        Text(
                          level.description,
                          style = MaterialTheme.typography.bodySmall,
                          color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                      }
                      if (selected) {
                        Icon(
                          Icons.Rounded.CheckCircle,
                          contentDescription = "Selected",
                          tint = MaterialTheme.colorScheme.primary,
                        )
                      }
                    }
                  }
                }

                Text(
                  text = "What would you like to learn? (Pick 1 or more)",
                  style = MaterialTheme.typography.titleMedium,
                )

                FlowRow(
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                  verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  LearningInterest.entries.forEach { interest ->
                    val isSelected = interest in selectedInterests
                    FilterChip(
                      selected = isSelected,
                      onClick = {
                        selectedInterests =
                          if (isSelected && selectedInterests.size > 1) {
                            selectedInterests - interest
                          } else {
                            selectedInterests + interest
                          }
                      },
                      label = { Text(interest.label) },
                      modifier = Modifier.testTag("interest_${interest.name.lowercase()}"),
                      colors =
                        FilterChipDefaults.filterChipColors(
                          selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                          selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        ),
                    )
                  }
                }

                Button(
                  onClick = {
                    quizIndex = 0
                    selectedOption = null
                    assessmentScore = 0
                    step = 3
                  },
                  modifier =
                    Modifier.fillMaxWidth().height(54.dp).testTag("onboarding_step2_next"),
                  shape = RoundedCornerShape(16.dp),
                ) {
                  Text("Start Quick Knowledge Check (6 Qs)")
                }
              }
            }

            3 -> {
              val question = assessmentQuestions[quizIndex]
              Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Surface(
                  color = MaterialTheme.colorScheme.tertiaryContainer,
                  shape = RoundedCornerShape(50),
                ) {
                  Text(
                    text =
                      "Knowledge Check • Question ${quizIndex + 1} of ${assessmentQuestions.size} • ${question.topicLabel}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                  )
                }

                Text(text = question.prompt, style = MaterialTheme.typography.titleLarge)

                question.options.forEachIndexed { idx, option ->
                  val isSelected = selectedOption == idx
                  val isAnswered = selectedOption != null
                  val isCorrect = idx == question.correctIndex

                  val bgColor =
                    when {
                      !isAnswered -> MaterialTheme.colorScheme.surface
                      isCorrect -> SuccessContainer
                      isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                      else -> MaterialTheme.colorScheme.surface
                    }

                  val borderColor =
                    when {
                      !isAnswered -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                      isCorrect -> SuccessGreen
                      isSelected && !isCorrect -> MaterialTheme.colorScheme.error
                      else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                    }

                  Card(
                    onClick = {
                      if (selectedOption == null) {
                        selectedOption = idx
                        if (idx == question.correctIndex) {
                          assessmentScore += 1
                        }
                      }
                    },
                    modifier = Modifier.fillMaxWidth().testTag("assessment_option_$idx"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = bgColor),
                    border = BorderStroke(1.5.dp, borderColor),
                  ) {
                    Text(
                      text = option,
                      style = MaterialTheme.typography.bodyLarge,
                      modifier = Modifier.padding(16.dp),
                    )
                  }
                }

                if (selectedOption != null) {
                  Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(16.dp),
                  ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                      Text(
                        text =
                          if (selectedOption == question.correctIndex) "Spot on!"
                          else "Good try — here's why:",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                      )
                      Spacer(Modifier.height(4.dp))
                      Text(
                        text = question.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                      )
                    }
                  }

                  Button(
                    onClick = {
                      if (quizIndex < assessmentQuestions.lastIndex) {
                        quizIndex += 1
                        selectedOption = null
                      } else {
                        step = 4
                      }
                    },
                    modifier =
                      Modifier.fillMaxWidth().height(54.dp).testTag("assessment_next_button"),
                    shape = RoundedCornerShape(16.dp),
                  ) {
                    Text(
                      if (quizIndex < assessmentQuestions.lastIndex) "Next Question"
                      else "Generate My Personalised Roadmap",
                    )
                  }
                }
              }
            }

            4 -> {
              Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Image(
                  painter = painterResource(R.drawable.img_roadmap_banner),
                  contentDescription = "Your personalised FinPath roadmap",
                  modifier =
                    Modifier.fillMaxWidth().height(170.dp).clip(RoundedCornerShape(22.dp)),
                  contentScale = ContentScale.Crop,
                )

                Text(
                  text =
                    if (studentName.isNotBlank()) "Your FinPath is ready, ${studentName.trim()}!"
                    else "Your Personalised FinPath Is Ready!",
                  style = MaterialTheme.typography.headlineSmall,
                )

                Card(
                  shape = RoundedCornerShape(20.dp),
                  colors =
                    CardDefaults.cardColors(
                      containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    ),
                ) {
                  Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    SummaryRow("Age Track", ageGroup.label)
                    SummaryRow("Knowledge Level", knowledgeLevel.label)
                    SummaryRow(
                      "Assessment Score",
                      "$assessmentScore / ${assessmentQuestions.size}",
                    )
                    SummaryRow(
                      "Top Priorities",
                      selectedInterests.take(3).joinToString(" • ") { it.shortLabel },
                    )
                  }
                }

                Text(
                  text =
                    "Based on both your age (${ageGroup.label}) and quiz check ($assessmentScore/${assessmentQuestions.size}), FinPath has ordered all 6 learning levels so you start with exactly what matters first—and unlock advanced investing concepts responsibly.",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Button(
                  onClick = {
                    onFinishOnboarding(
                      studentName,
                      ageGroup,
                      knowledgeLevel,
                      selectedInterests,
                      parentalConsent,
                      assessmentScore,
                      assessmentQuestions.size,
                    )
                  },
                  modifier =
                    Modifier.fillMaxWidth().height(54.dp).testTag("enter_finpath_button"),
                  shape = RoundedCornerShape(16.dp),
                ) {
                  Text("Open My Learning Dashboard", style = MaterialTheme.typography.labelLarge)
                }

                OutlinedButton(
                  onClick = { step = 1 },
                  modifier = Modifier.fillMaxWidth(),
                  shape = RoundedCornerShape(14.dp),
                ) {
                  Text("Edit My Answers")
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun FeatureBullet(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  title: String,
  body: String,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(12.dp),
    verticalAlignment = Alignment.Top,
  ) {
    Surface(
      color = MaterialTheme.colorScheme.primaryContainer,
      shape = RoundedCornerShape(12.dp),
      modifier = Modifier.size(42.dp),
    ) {
      Box(contentAlignment = Alignment.Center) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(22.dp),
        )
      }
    }
    Column(modifier = Modifier.weight(1f)) {
      Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
      Text(
        body,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

@Composable
private fun SummaryRow(label: String, value: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(
      label,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
    )
    Text(
      value,
      style = MaterialTheme.typography.labelLarge,
      color = MaterialTheme.colorScheme.onPrimaryContainer,
    )
  }
}
