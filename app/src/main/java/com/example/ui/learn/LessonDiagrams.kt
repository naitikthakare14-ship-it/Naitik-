package com.example.ui.learn

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.data.model.DiagramType
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.IndigoSecondary
import com.example.ui.theme.SaffronTertiary

@Composable
fun LessonVisualDiagram(
  diagramType: DiagramType,
  modifier: Modifier = Modifier,
) {
  val caption =
    when (diagramType) {
      DiagramType.MONEY_EVOLUTION -> "Evolution: Barter Swap → Coins & Notes → Digital UPI"
      DiagramType.NEEDS_VS_WANTS -> "Priority Split: Cover Essentials (Needs) Before Upgrades (Wants)"
      DiagramType.POCKET_MONEY_SPLIT -> "50/30/20 Teen Rule: 50% Needs • 30% Wants • 20% Savings"
      DiagramType.SAVING_GOAL_LADDER -> "Goal Ladder: Weekly Milestones Turn Big ₹ Targets Into Reality"
      DiagramType.BANK_INTEREST_FLOW -> "Bank Flow: Savers Deposit (Earn 3–7%) → Bank Lends (8–12%)"
      DiagramType.UPI_SAFETY_SHIELD -> "UPI Rule: PIN Is ONLY for Sending Out • Never to Receive"
      DiagramType.INFLATION_EROSION -> "Inflation Impact: Same ₹100 Note Buys Fewer Items Over Years"
      DiagramType.COMPOUND_VS_SIMPLE -> "Growth Curve: Compound Interest Snowballs vs Flat Simple Interest"
      DiagramType.INVESTMENT_SPECTRUM -> "Risk-Return Ladder: Savings/FD → Bonds → Mutual Funds → Shares"
      DiagramType.DIVERSIFICATION_BASKET -> "Diversification: Mix Assets & Sectors Instead of 1 Single Bet"
      DiagramType.SCAM_RED_FLAGS -> "Scam Alert: Fake Urgency + Pay-First + Guaranteed Profit = Trap"
      DiagramType.BUSINESS_PROFIT_FLOW -> "Business Maths: Revenue (₹800) − Costs (₹400) = Profit (₹400)"
    }

  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(18.dp),
    colors =
      CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
      ),
  ) {
    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Text(
        text = "Visual Concept Diagram",
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.primary,
      )

      val primaryColor = MaterialTheme.colorScheme.primary
      val secondaryColor = MaterialTheme.colorScheme.secondary
      val tertiaryColor = MaterialTheme.colorScheme.tertiary
      val trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)

      Canvas(modifier = Modifier.fillMaxWidth().height(120.dp)) {
        val w = size.width
        val h = size.height

        when (diagramType) {
          DiagramType.POCKET_MONEY_SPLIT, DiagramType.NEEDS_VS_WANTS -> {
            val barY = h * 0.35f
            val barH = 34.dp.toPx()
            val needsW = w * 0.50f
            val wantsW = w * 0.30f
            val saveW = w * 0.20f
            drawRoundRect(
              color = primaryColor,
              topLeft = Offset(0f, barY),
              size = Size(needsW - 4f, barH),
              cornerRadius = CornerRadius(12f, 12f),
            )
            drawRoundRect(
              color = tertiaryColor,
              topLeft = Offset(needsW + 2f, barY),
              size = Size(wantsW - 4f, barH),
              cornerRadius = CornerRadius(12f, 12f),
            )
            drawRoundRect(
              color = secondaryColor,
              topLeft = Offset(needsW + wantsW + 4f, barY),
              size = Size(saveW - 4f, barH),
              cornerRadius = CornerRadius(12f, 12f),
            )
          }

          DiagramType.COMPOUND_VS_SIMPLE -> {
            // Simple interest straight line
            drawLine(
              color = secondaryColor,
              start = Offset(w * 0.08f, h * 0.85f),
              end = Offset(w * 0.92f, h * 0.52f),
              strokeWidth = 6f,
              cap = StrokeCap.Round,
            )
            // Compound interest exponential curve
            val path =
              Path().apply {
                moveTo(w * 0.08f, h * 0.85f)
                cubicTo(w * 0.45f, h * 0.78f, w * 0.72f, h * 0.48f, w * 0.92f, h * 0.12f)
              }
            drawPath(
              path = path,
              color = primaryColor,
              style = Stroke(width = 8f, cap = StrokeCap.Round),
            )
            drawCircle(color = tertiaryColor, radius = 10f, center = Offset(w * 0.92f, h * 0.12f))
          }

          DiagramType.SAVING_GOAL_LADDER, DiagramType.INVESTMENT_SPECTRUM -> {
            val steps = 4
            val stepW = (w * 0.8f) / steps
            for (i in 0 until steps) {
              val barHeight = h * (0.25f + i * 0.2f)
              val x = w * 0.1f + i * stepW + 8f
              val color =
                when (i) {
                  0 -> primaryColor.copy(alpha = 0.6f)
                  1 -> primaryColor
                  2 -> secondaryColor
                  else -> tertiaryColor
                }
              drawRoundRect(
                color = color,
                topLeft = Offset(x, h - barHeight),
                size = Size(stepW - 16f, barHeight),
                cornerRadius = CornerRadius(14f, 14f),
              )
            }
          }

          DiagramType.INFLATION_EROSION -> {
            val bars = listOf(0.85f, 0.70f, 0.56f, 0.44f)
            val barW = (w * 0.75f) / bars.size
            bars.forEachIndexed { i, ratio ->
              val bh = h * ratio
              drawRoundRect(
                color = if (i == 0) primaryColor else Color(0xFFD97706).copy(alpha = 1f - i * 0.15f),
                topLeft = Offset(w * 0.12f + i * barW + 8f, h - bh),
                size = Size(barW - 16f, bh),
                cornerRadius = CornerRadius(12f, 12f),
              )
            }
          }

          DiagramType.DIVERSIFICATION_BASKET -> {
            val center = Offset(w * 0.5f, h * 0.5f)
            val radius = h * 0.42f
            val topLeft = Offset(center.x - radius, center.y - radius)
            val arcSize = Size(radius * 2, radius * 2)
            drawArc(EmeraldPrimary, startAngle = -90f, sweepAngle = 140f, useCenter = true, topLeft = topLeft, size = arcSize)
            drawArc(IndigoSecondary, startAngle = 50f, sweepAngle = 120f, useCenter = true, topLeft = topLeft, size = arcSize)
            drawArc(SaffronTertiary, startAngle = 170f, sweepAngle = 100f, useCenter = true, topLeft = topLeft, size = arcSize)
          }

          DiagramType.UPI_SAFETY_SHIELD, DiagramType.SCAM_RED_FLAGS -> {
            drawRoundRect(
              color = trackColor,
              topLeft = Offset(w * 0.08f, h * 0.2f),
              size = Size(w * 0.84f, h * 0.6f),
              cornerRadius = CornerRadius(24f, 24f),
            )
            drawCircle(
              color = if (diagramType == DiagramType.SCAM_RED_FLAGS) ErrorCrimson else primaryColor,
              radius = h * 0.24f,
              center = Offset(w * 0.26f, h * 0.5f),
            )
            drawLine(
              color = primaryColor,
              start = Offset(w * 0.45f, h * 0.42f),
              end = Offset(w * 0.82f, h * 0.42f),
              strokeWidth = 10f,
              cap = StrokeCap.Round,
            )
            drawLine(
              color = secondaryColor,
              start = Offset(w * 0.45f, h * 0.60f),
              end = Offset(w * 0.72f, h * 0.60f),
              strokeWidth = 10f,
              cap = StrokeCap.Round,
            )
          }

          else -> {
            // 3 connected milestone nodes (Money evolution, Bank flow, Business profit flow)
            val points = listOf(Offset(w * 0.18f, h * 0.5f), Offset(w * 0.5f, h * 0.5f), Offset(w * 0.82f, h * 0.5f))
            drawLine(color = trackColor, start = points[0], end = points[2], strokeWidth = 10f)
            points.forEachIndexed { idx, pt ->
              val col =
                when (idx) {
                  0 -> primaryColor
                  1 -> secondaryColor
                  else -> tertiaryColor
                }
              drawCircle(color = col, radius = 26f, center = pt)
            }
          }
        }
      }

      Row(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = caption,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}
