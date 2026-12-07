package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.LockClock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.RoadmapStatus
import com.example.ui.theme.MonoNumberStyle
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningContainer
import kotlin.math.roundToLong

fun formatInr(amount: Double): String = formatInr(amount.roundToLong())

fun formatInr(amount: Long): String {
  val negative = amount < 0
  val digits = kotlin.math.abs(amount).toString()
  val formatted =
    if (digits.length <= 3) {
      digits
    } else {
      val lastThree = digits.takeLast(3)
      val rest = digits.dropLast(3)
      val groupedRest =
        rest.reversed().chunked(2).joinToString(",").reversed()
      "$groupedRest,$lastThree"
    }
  return if (negative) "-₹$formatted" else "₹$formatted"
}

@Composable
fun XpAndStreakRow(
  xp: Int,
  streakDays: Int,
  levelNumber: Int,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier = modifier,
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Surface(
      color = MaterialTheme.colorScheme.tertiaryContainer,
      shape = RoundedCornerShape(50),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          imageVector = Icons.Rounded.AutoAwesome,
          contentDescription = "XP points",
          tint = MaterialTheme.colorScheme.tertiary,
          modifier = Modifier.size(16.dp),
        )
        Spacer(Modifier.width(4.dp))
        Text(
          text = "$xp XP",
          style = MonoNumberStyle.copy(fontSize = MaterialTheme.typography.labelMedium.fontSize),
          color = MaterialTheme.colorScheme.onTertiaryContainer,
        )
      }
    }

    Surface(
      color = MaterialTheme.colorScheme.primaryContainer,
      shape = RoundedCornerShape(50),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          imageVector = Icons.Rounded.LocalFireDepartment,
          contentDescription = "Learning streak",
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(16.dp),
        )
        Spacer(Modifier.width(4.dp))
        Text(
          text = "${streakDays}d • Lvl $levelNumber",
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
      }
    }
  }
}

@Composable
fun RoadmapStatusPill(status: RoadmapStatus, modifier: Modifier = Modifier) {
  val (label, bg, fg, icon) =
    when (status) {
      RoadmapStatus.LEARN_FIRST ->
        Quad(
          "Learn First",
          MaterialTheme.colorScheme.primary,
          MaterialTheme.colorScheme.onPrimary,
          Icons.Rounded.PlayArrow,
        )
      RoadmapStatus.CURRENT ->
        Quad(
          "Current Step",
          MaterialTheme.colorScheme.secondary,
          MaterialTheme.colorScheme.onSecondary,
          Icons.Rounded.PlayArrow,
        )
      RoadmapStatus.NEEDS_REVISION ->
        Quad("Needs Revision", WarningContainer, WarningAmber, Icons.Rounded.Refresh)
      RoadmapStatus.COMPLETED ->
        Quad("Completed", SuccessContainer, SuccessGreen, Icons.Rounded.CheckCircle)
      RoadmapStatus.UP_NEXT ->
        Quad(
          "Up Next",
          MaterialTheme.colorScheme.surfaceVariant,
          MaterialTheme.colorScheme.onSurfaceVariant,
          Icons.Rounded.Schedule,
        )
      RoadmapStatus.UPCOMING_AGE_LOCKED_PREVIEW ->
        Quad(
          "Age 16+ Preview",
          MaterialTheme.colorScheme.tertiaryContainer,
          MaterialTheme.colorScheme.onTertiaryContainer,
          Icons.Rounded.LockClock,
        )
    }

  Row(
    modifier =
      modifier
        .clip(RoundedCornerShape(50))
        .background(bg)
        .padding(horizontal = 10.dp, vertical = 5.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    Icon(imageVector = icon, contentDescription = null, tint = fg, modifier = Modifier.size(14.dp))
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = fg,
      fontWeight = FontWeight.SemiBold,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}

@Composable
fun EducationalDisclaimerBanner(
  text: String = "Educational simulation only • No real money, stock tips, or financial advice.",
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
    shape = RoundedCornerShape(14.dp),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(
        imageVector = Icons.Rounded.Info,
        contentDescription = "Educational notice",
        tint = MaterialTheme.colorScheme.secondary,
        modifier = Modifier.size(18.dp),
      )
      Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSecondaryContainer,
      )
    }
  }
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
