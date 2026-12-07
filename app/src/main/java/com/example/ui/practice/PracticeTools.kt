package com.example.ui.practice

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.local.SpendingEntryEntity
import com.example.data.model.SpendingCategory
import com.example.ui.components.formatInr
import com.example.ui.theme.MonoNumberStyle
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningContainer
import kotlin.math.ceil
import kotlin.math.pow
import kotlin.math.roundToInt

@Composable
fun MonthlyBudgetPlannerTool(onBudgetInteracted: () -> Unit) {
  var incomeText by remember { mutableStateOf("2000") }
  var needsPct by remember { mutableFloatStateOf(50f) }
  var wantsPct by remember { mutableFloatStateOf(30f) }

  LaunchedEffect(Unit) { onBudgetInteracted() }

  val monthlyIncome = incomeText.toLongOrNull()?.coerceAtLeast(0L) ?: 0L
  val savingsPct = (100f - needsPct - wantsPct).coerceAtLeast(0f)

  val needsAmount = (monthlyIncome * needsPct / 100.0).toLong()
  val wantsAmount = (monthlyIncome * wantsPct / 100.0).toLong()
  val savingsAmount = (monthlyIncome - needsAmount - wantsAmount).coerceAtLeast(0L)

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Monthly Budget Planner (50/30/20)", style = MaterialTheme.typography.titleLarge)
      Text(
        "Adjust your pocket money or monthly allowance and see how each bucket balances.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      OutlinedTextField(
        value = incomeText,
        onValueChange = { input -> incomeText = input.filter { it.isDigit() }.take(7) },
        label = { Text("Monthly Pocket Money / Income (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("budget_income_input"),
        shape = RoundedCornerShape(14.dp),
      )

      // Visual segmented bar
      val nFrac = (needsPct / 100f).coerceIn(0.05f, 1f)
      val wFrac = (wantsPct / 100f).coerceIn(0.05f, 1f)
      val sFrac = (savingsPct / 100f).coerceAtLeast(0.01f)
      Row(
        modifier = Modifier.fillMaxWidth().height(16.dp).clip(RoundedCornerShape(10.dp)),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
      ) {
        Box(modifier = Modifier.weight(nFrac).height(16.dp).background(MaterialTheme.colorScheme.primary))
        Box(modifier = Modifier.weight(wFrac).height(16.dp).background(MaterialTheme.colorScheme.tertiary))
        Box(modifier = Modifier.weight(sFrac).height(16.dp).background(MaterialTheme.colorScheme.secondary))
      }

      Text("Needs: ${needsPct.roundToInt()}% (${formatInr(needsAmount)})", style = MaterialTheme.typography.labelLarge)
      Slider(
        value = needsPct,
        onValueChange = { newVal ->
          needsPct = newVal.coerceIn(20f, 80f)
          if (needsPct + wantsPct > 95f) wantsPct = 95f - needsPct
        },
        valueRange = 20f..80f,
      )

      Text("Wants: ${wantsPct.roundToInt()}% (${formatInr(wantsAmount)})", style = MaterialTheme.typography.labelLarge)
      Slider(
        value = wantsPct,
        onValueChange = { newVal -> wantsPct = newVal.coerceIn(5f, 95f - needsPct) },
        valueRange = 5f..60f,
      )

      Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(14.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(14.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column {
            Text("Planned Monthly Savings", style = MaterialTheme.typography.labelMedium)
            Text("${savingsPct.roundToInt()}% of allowance", style = MaterialTheme.typography.bodySmall)
          }
          Text(
            formatInr(savingsAmount),
            style = MonoNumberStyle.copy(fontSize = MaterialTheme.typography.titleLarge.fontSize),
            color = MaterialTheme.colorScheme.secondary,
          )
        }
      }
    }
  }
}

@Composable
fun SavingsGoalCalculatorTool() {
  var goalName by remember { mutableStateOf("Scientific Calculator & Books") }
  var targetText by remember { mutableStateOf("3600") }
  var savedText by remember { mutableStateOf("600") }
  var monthlyText by remember { mutableStateOf("500") }

  val target = targetText.toLongOrNull()?.coerceAtLeast(0L) ?: 0L
  val alreadySaved = savedText.toLongOrNull()?.coerceAtLeast(0L) ?: 0L
  val monthly = monthlyText.toLongOrNull()?.coerceAtLeast(0L) ?: 0L
  val remaining = (target - alreadySaved).coerceAtLeast(0L)
  val monthsNeeded = if (monthly > 0 && remaining > 0) ceil(remaining.toDouble() / monthly).toInt() else 0
  val progress = if (target > 0) (alreadySaved.toFloat() / target).coerceIn(0f, 1f) else 0f

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Savings Goal Calculator", style = MaterialTheme.typography.titleLarge)

      OutlinedTextField(
        value = goalName,
        onValueChange = { goalName = it.take(40) },
        label = { Text("What are you saving for?") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
      )

      Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
          value = targetText,
          onValueChange = { targetText = it.filter { c -> c.isDigit() }.take(7) },
          label = { Text("Target (₹)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          singleLine = true,
          modifier = Modifier.weight(1f).testTag("goal_target_input"),
          shape = RoundedCornerShape(14.dp),
        )
        OutlinedTextField(
          value = savedText,
          onValueChange = { savedText = it.filter { c -> c.isDigit() }.take(7) },
          label = { Text("Saved (₹)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          singleLine = true,
          modifier = Modifier.weight(1f),
          shape = RoundedCornerShape(14.dp),
        )
      }

      OutlinedTextField(
        value = monthlyText,
        onValueChange = { monthlyText = it.filter { c -> c.isDigit() }.take(7) },
        label = { Text("Monthly Saving Plan (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
      )

      LinearProgressIndicator(
        progress = { progress },
        modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(8.dp)),
      )

      Surface(
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = RoundedCornerShape(14.dp),
      ) {
        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text =
              when {
                remaining == 0L && target > 0L -> "Goal already reached for $goalName!"
                monthly == 0L -> "Enter a monthly saving amount above ₹0 to calculate time."
                else -> "Estimated Time: $monthsNeeded month(s) (~${monthsNeeded * 4} weeks)"
              },
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
          )
          Text(
            text = "Remaining needed: ${formatInr(remaining)} • Weekly pace: ${formatInr((monthly / 4.0))}/wk",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
          )
        }
      }
    }
  }
}

@Composable
fun SimpleInterestTool() {
  var principalText by remember { mutableStateOf("5000") }
  var rate by remember { mutableFloatStateOf(7f) }
  var years by remember { mutableFloatStateOf(3f) }

  val p = principalText.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
  val r = rate.toDouble()
  val t = years.toDouble()
  val interest = (p * r * t) / 100.0
  val total = p + interest

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Simple Interest Calculator", style = MaterialTheme.typography.titleLarge)
      Text(
        "Formula: SI = (P × R × T) ÷ 100",
        style = MonoNumberStyle.copy(fontSize = MaterialTheme.typography.bodyMedium.fontSize),
        color = MaterialTheme.colorScheme.primary,
      )

      OutlinedTextField(
        value = principalText,
        onValueChange = { principalText = it.filter { c -> c.isDigit() }.take(8) },
        label = { Text("Principal Amount (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("si_principal_input"),
        shape = RoundedCornerShape(14.dp),
      )

      Text("Annual Interest Rate: ${rate.roundToInt()}% p.a.", style = MaterialTheme.typography.labelLarge)
      Slider(value = rate, onValueChange = { rate = it }, valueRange = 1f..15f, steps = 13)

      Text("Time Period: ${years.roundToInt()} year(s)", style = MaterialTheme.typography.labelLarge)
      Slider(value = years, onValueChange = { years = it }, valueRange = 1f..15f, steps = 13)

      Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(
          color = MaterialTheme.colorScheme.tertiaryContainer,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.weight(1f),
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Text("Interest Earned", style = MaterialTheme.typography.labelSmall)
            Text(formatInr(interest), style = MonoNumberStyle)
          }
        }
        Surface(
          color = MaterialTheme.colorScheme.primaryContainer,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.weight(1f),
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Text("Total Value", style = MaterialTheme.typography.labelSmall)
            Text(formatInr(total), style = MonoNumberStyle)
          }
        }
      }
    }
  }
}

@Composable
fun CompoundInterestTool() {
  var principalText by remember { mutableStateOf("5000") }
  var monthlyAddText by remember { mutableStateOf("500") }
  var rate by remember { mutableFloatStateOf(10f) }
  var years by remember { mutableFloatStateOf(10f) }

  val p = principalText.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
  val m = monthlyAddText.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
  val rAnnual = rate.toDouble() / 100.0
  val totalYears = years.roundToInt().coerceAtLeast(1)

  val yearlyCompound =
    remember(p, m, rAnnual, totalYears) {
      val list = mutableListOf(p)
      var bal = p
      val monthlyRate = rAnnual / 12.0
      for (yr in 1..totalYears) {
        repeat(12) { bal = (bal + m) * (1.0 + monthlyRate) }
        list.add(bal)
      }
      list
    }

  val totalContributed = p + (m * 12 * totalYears)
  val finalCompound = yearlyCompound.last()
  val interestEarned = (finalCompound - totalContributed).coerceAtLeast(0.0)
  val ruleOf72Years = if (rate > 0f) (72f / rate) else 0f

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Compound Interest Learning Lab", style = MaterialTheme.typography.titleLarge)
      Text(
        "Educational growth simulation showing how monthly habits + time snowball.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
          value = principalText,
          onValueChange = { principalText = it.filter { c -> c.isDigit() }.take(8) },
          label = { Text("Start ₹") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          singleLine = true,
          modifier = Modifier.weight(1f),
          shape = RoundedCornerShape(14.dp),
        )
        OutlinedTextField(
          value = monthlyAddText,
          onValueChange = { monthlyAddText = it.filter { c -> c.isDigit() }.take(7) },
          label = { Text("Monthly ₹") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          singleLine = true,
          modifier = Modifier.weight(1f),
          shape = RoundedCornerShape(14.dp),
        )
      }

      Text("Simulated Annual Rate: ${rate.roundToInt()}% (Rule of 72: doubles in ~${"%.1f".format(ruleOf72Years)} yrs)", style = MaterialTheme.typography.labelLarge)
      Slider(value = rate, onValueChange = { rate = it }, valueRange = 2f..15f, steps = 12)

      Text("Time Horizon: $totalYears years", style = MaterialTheme.typography.labelLarge)
      Slider(value = years, onValueChange = { years = it }, valueRange = 1f..25f, steps = 23)

      // Growth curve canvas
      val curveColor = MaterialTheme.colorScheme.primary
      val contribColor = MaterialTheme.colorScheme.secondary
      Canvas(modifier = Modifier.fillMaxWidth().height(120.dp)) {
        val maxVal = yearlyCompound.maxOrNull()?.coerceAtLeast(1.0) ?: 1.0
        val w = size.width
        val h = size.height

        // Contributed straight line
        val startY = h - ((p / maxVal).toFloat() * (h * 0.85f)) - 10f
        val endContribY = h - ((totalContributed / maxVal).toFloat() * (h * 0.85f)) - 10f
        drawLine(
          color = contribColor,
          start = Offset(12f, startY),
          end = Offset(w - 12f, endContribY),
          strokeWidth = 5f,
          cap = StrokeCap.Round,
        )

        // Compound curve
        val path = Path()
        yearlyCompound.forEachIndexed { idx, value ->
          val x = 12f + (idx.toFloat() / totalYears) * (w - 24f)
          val y = h - ((value / maxVal).toFloat() * (h * 0.85f)) - 10f
          if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(path = path, color = curveColor, style = Stroke(width = 8f, cap = StrokeCap.Round))
      }

      Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(
          color = MaterialTheme.colorScheme.secondaryContainer,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.weight(1f),
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Text("Total Put In", style = MaterialTheme.typography.labelSmall)
            Text(formatInr(totalContributed), style = MonoNumberStyle)
          }
        }
        Surface(
          color = MaterialTheme.colorScheme.primaryContainer,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.weight(1f),
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Text("Compounded Total", style = MaterialTheme.typography.labelSmall)
            Text(formatInr(finalCompound), style = MonoNumberStyle)
          }
        }
      }

      Text(
        "Simulated compound growth earned: ${formatInr(interestEarned)} (Educational illustration only—actual returns vary by product & risk).",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

private data class SortCard(
  val item: String,
  val price: String,
  val isNeed: Boolean,
  val reason: String,
)

@Composable
fun NeedsVsWantsActivityTool() {
  val cards = remember {
    listOf(
      SortCard("CBSE Maths & Science Textbooks", "₹420", true, "Essential for school learning."),
      SortCard("Trending RGB Gaming Mouse", "₹1,499", false, "Cool upgrade, not essential when a basic mouse works."),
      SortCard("Monthly School Bus Pass", "₹350", true, "Required daily commute to attend school."),
      SortCard("Daily ₹90 Iced Frappe Café Drink", "₹90", false, "Nice treat, not a daily necessity."),
      SortCard("Prescription Spectacles Repair", "₹300", true, "Necessary for eyesight and studying."),
      SortCard("Battle Pass In-Game Skins", "₹499", false, "Entertainment Want—plan from Wants budget."),
      SortCard("Healthy Home-Cooked Lunch Box", "₹60", true, "Daily nutrition is a fundamental Need."),
      SortCard("Limited-Edition Sneakers (3rd pair)", "₹3,200", false, "Extra fashion pair beyond basic footwear."),
    )
  }

  var idx by remember { mutableIntStateOf(0) }
  var score by remember { mutableIntStateOf(0) }
  var pickedNeed by remember { mutableStateOf<Boolean?>(null) }

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Needs vs Wants Activity", style = MaterialTheme.typography.titleLarge)

      if (idx < cards.size) {
        val current = cards[idx]
        Text(
          "Card ${idx + 1} of ${cards.size} • Score: $score",
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.primary,
        )

        Surface(
          color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
          shape = RoundedCornerShape(18.dp),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(current.item, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(current.price, style = MonoNumberStyle, color = MaterialTheme.colorScheme.primary)
          }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
          Button(
            onClick = {
              if (pickedNeed == null) {
                pickedNeed = true
                if (current.isNeed) score += 1
              }
            },
            modifier = Modifier.weight(1f).height(48.dp).testTag("sort_need_button"),
            shape = RoundedCornerShape(14.dp),
          ) {
            Text("NEED")
          }
          OutlinedButton(
            onClick = {
              if (pickedNeed == null) {
                pickedNeed = false
                if (!current.isNeed) score += 1
              }
            },
            modifier = Modifier.weight(1f).height(48.dp).testTag("sort_want_button"),
            shape = RoundedCornerShape(14.dp),
          ) {
            Text("WANT")
          }
        }

        if (pickedNeed != null) {
          val right = pickedNeed == current.isNeed
          Surface(
            color = if (right) SuccessContainer else WarningContainer,
            shape = RoundedCornerShape(14.dp),
          ) {
            Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
              Text(
                if (right) "Spot on!" else "Actually a ${if (current.isNeed) "NEED" else "WANT"}",
                style = MaterialTheme.typography.labelLarge,
                color = if (right) SuccessGreen else WarningAmber,
              )
              Text(current.reason, style = MaterialTheme.typography.bodySmall)
            }
          }
          Button(
            onClick = {
              idx += 1
              pickedNeed = null
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
          ) {
            Text(if (idx < cards.lastIndex) "Next Card" else "Finish Activity")
          }
        }
      } else {
        Text(
          "Activity Complete! Score: $score / ${cards.size}",
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.primary,
        )
        Text(
          "Great practice filtering everyday student purchases before spending!",
          style = MaterialTheme.typography.bodyMedium,
        )
        OutlinedButton(
          onClick = {
            idx = 0
            score = 0
            pickedNeed = null
          },
          modifier = Modifier.fillMaxWidth(),
        ) {
          Icon(Icons.Rounded.Refresh, contentDescription = null)
          Spacer(Modifier.size(6.dp))
          Text("Play Again")
        }
      }
    }
  }
}

@Composable
fun SpendingTrackerTool(
  entries: List<SpendingEntryEntity>,
  onAddEntry: (title: String, amountInr: Int, category: SpendingCategory) -> Unit,
  onDeleteEntry: (Int) -> Unit,
) {
  var title by remember { mutableStateOf("") }
  var amountText by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf(SpendingCategory.WANTS) }
  var inputError by remember { mutableStateOf<String?>(null) }

  val needsTotal = entries.filter { it.category == SpendingCategory.NEEDS.name }.sumOf { it.amountInr }
  val wantsTotal = entries.filter { it.category == SpendingCategory.WANTS.name }.sumOf { it.amountInr }
  val savingsTotal = entries.filter { it.category == SpendingCategory.SAVINGS.name }.sumOf { it.amountInr }

  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
      Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Practice Spending Tracker", style = MaterialTheme.typography.titleLarge)
        Text(
          "Log sample or pocket-money expenses locally on your device—never connected to real bank accounts.",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          CategoryPill("Needs", formatInr(needsTotal.toLong()), Modifier.weight(1f))
          CategoryPill("Wants", formatInr(wantsTotal.toLong()), Modifier.weight(1f))
          CategoryPill("Saved", formatInr(savingsTotal.toLong()), Modifier.weight(1f))
        }

        OutlinedTextField(
          value = title,
          onValueChange = {
            title = it.take(40)
            inputError = null
          },
          label = { Text("Item (e.g., Bus pass, Juice, Book)") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("tracker_title_input"),
          shape = RoundedCornerShape(14.dp),
        )

        OutlinedTextField(
          value = amountText,
          onValueChange = {
            amountText = it.filter { c -> c.isDigit() }.take(6)
            inputError = null
          },
          label = { Text("Amount (₹)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("tracker_amount_input"),
          shape = RoundedCornerShape(14.dp),
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          SpendingCategory.entries.forEach { cat ->
            FilterChip(
              selected = selectedCategory == cat,
              onClick = { selectedCategory = cat },
              label = { Text(cat.label) },
            )
          }
        }

        if (inputError != null) {
          Text(
            text = inputError!!,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error,
          )
        }

        Button(
          onClick = {
            val amt = amountText.toIntOrNull() ?: 0
            if (title.isBlank() || amt <= 0) {
              inputError = "Please enter an item name and amount greater than ₹0."
            } else {
              onAddEntry(title, amt, selectedCategory)
              title = ""
              amountText = ""
            }
          },
          modifier = Modifier.fillMaxWidth().height(48.dp).testTag("tracker_add_button"),
          shape = RoundedCornerShape(14.dp),
        ) {
          Icon(Icons.Rounded.Add, contentDescription = null)
          Spacer(Modifier.size(6.dp))
          Text("Add Practice Entry")
        }
      }
    }

    if (entries.isEmpty()) {
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      ) {
        Text(
          "No entries yet—add a practice expense above to track your Needs, Wants & Savings!",
          style = MaterialTheme.typography.bodyMedium,
          modifier = Modifier.padding(16.dp),
        )
      }
    } else {
      entries.forEach { entry ->
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(entry.title, style = MaterialTheme.typography.titleSmall)
              Text(
                "${entry.category} • ${entry.dateLabel}${if (entry.isSample) " (Sample)" else ""}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                formatInr(entry.amountInr.toLong()),
                style = MonoNumberStyle,
                color = MaterialTheme.colorScheme.primary,
              )
              IconButton(
                onClick = { onDeleteEntry(entry.id) },
                modifier = Modifier.testTag("delete_entry_${entry.id}"),
              ) {
                Icon(
                  Icons.Rounded.Delete,
                  contentDescription = "Delete entry",
                  tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun CategoryPill(label: String, value: String, modifier: Modifier = Modifier) {
  Surface(
    modifier = modifier,
    color = MaterialTheme.colorScheme.surfaceVariant,
    shape = RoundedCornerShape(12.dp),
  ) {
    Column(modifier = Modifier.padding(10.dp)) {
      Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
      Text(value, style = MonoNumberStyle.copy(fontSize = MaterialTheme.typography.labelLarge.fontSize))
    }
  }
}
