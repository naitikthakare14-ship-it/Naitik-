package com.example.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.FinPathSnapshot
import com.example.data.model.SpendingCategory
import com.example.ui.components.EducationalDisclaimerBanner

enum class PracticeToolTab(val label: String) {
  BUDGET("Budget Planner"),
  SAVINGS_GOAL("Savings Goal"),
  SIMPLE_INTEREST("Simple Interest"),
  COMPOUND_INTEREST("Compound Interest"),
  NEEDS_WANTS("Needs vs Wants"),
  SPENDING_TRACKER("Spending Tracker"),
}

@Composable
fun PracticeScreen(
  snapshot: FinPathSnapshot,
  onBudgetInteracted: () -> Unit,
  onAddSpendingEntry: (String, Int, SpendingCategory) -> Unit,
  onDeleteSpendingEntry: (Int) -> Unit,
) {
  var selectedTab by rememberSaveable { mutableStateOf(PracticeToolTab.BUDGET) }

  LazyColumn(
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    item {
      Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Text("Financial Practice Lab", style = MaterialTheme.typography.headlineMedium)
        EducationalDisclaimerBanner(
          text = "Fictional & educational simulations only. No real-money payments, brokerage links, or guaranteed returns.",
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          items(PracticeToolTab.entries) { tab ->
            FilterChip(
              selected = selectedTab == tab,
              onClick = { selectedTab = tab },
              label = { Text(tab.label) },
              modifier = Modifier.testTag("practice_tab_${tab.name.lowercase()}"),
            )
          }
        }

        when (selectedTab) {
          PracticeToolTab.BUDGET -> MonthlyBudgetPlannerTool(onBudgetInteracted = onBudgetInteracted)
          PracticeToolTab.SAVINGS_GOAL -> SavingsGoalCalculatorTool()
          PracticeToolTab.SIMPLE_INTEREST -> SimpleInterestTool()
          PracticeToolTab.COMPOUND_INTEREST -> CompoundInterestTool()
          PracticeToolTab.NEEDS_WANTS -> NeedsVsWantsActivityTool()
          PracticeToolTab.SPENDING_TRACKER ->
            SpendingTrackerTool(
              entries = snapshot.spendingEntries,
              onAddEntry = onAddSpendingEntry,
              onDeleteEntry = onDeleteSpendingEntry,
            )
        }

        Spacer(Modifier.height(16.dp))
      }
    }
  }
}
