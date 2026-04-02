package org.nsh07.pomodoro.ui.statsScreen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.shapes
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEachIndexed
import org.jetbrains.compose.resources.stringResource
import org.nsh07.pomodoro.data.PeriodComparison
import org.nsh07.pomodoro.utils.millisecondsToHoursMinutes
import org.nsh07.pomodoro.utils.millisecondsToMinutes
import tomato.shared.generated.resources.Res
import tomato.shared.generated.resources.current_week
import tomato.shared.generated.resources.previous_week

@Composable
fun WeekOverWeekComparisonCard(
    comparison: PeriodComparison,
    modifier: Modifier = Modifier
) {
    val delta = comparison.totalDelta
    val maxValue = maxOf(
        comparison.currentValues.maxOrNull() ?: 0L,
        comparison.previousValues.maxOrNull() ?: 0L,
        1L
    )
    val trendColor = when {
        delta > 0 -> colorScheme.primary
        delta < 0 -> colorScheme.error
        else -> colorScheme.onSurfaceVariant
    }

    Surface(
        shape = shapes.large,
        color = colorScheme.surfaceContainerLow,
        tonalElevation = 2.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Bottom,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(108.dp)
            ) {
                comparison.labels.fastForEachIndexed { index, label ->
                    val previousValue =
                        comparison.previousValues.getOrElse(index) { 0L }
                    val currentValue =
                        comparison.currentValues.getOrElse(index) { 0L }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            contentAlignment = Alignment.BottomCenter,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        ) {
                            TrendBar(
                                value = previousValue,
                                maxValue = maxValue,
                                color = colorScheme.surfaceVariant,
                                modifier = Modifier.fillMaxHeight()
                            )
                            TrendBar(
                                value = currentValue,
                                maxValue = maxValue,
                                color = trendColor,
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .width(14.dp)
                            )
                        }
                        Text(
                            text = label,
                            style = typography.labelSmall,
                            color = colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LegendDot(color = trendColor)
                Text(
                    text = stringResource(Res.string.current_week),
                    style = typography.labelMedium,
                    color = colorScheme.onSurfaceVariant
                )
                LegendDot(color = colorScheme.surfaceVariant)
                Text(
                    text = stringResource(Res.string.previous_week),
                    style = typography.labelMedium,
                    color = colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun TrendBar(
    value: Long,
    maxValue: Long,
    color: Color,
    modifier: Modifier = Modifier
) {
    val fraction = if (maxValue == 0L) 0f else value.toFloat() / maxValue.toFloat()

    Box(
        contentAlignment = Alignment.BottomCenter,
        modifier = modifier
    ) {
        Spacer(
            Modifier
                .width(22.dp)
                .fillMaxHeight(fraction.coerceAtLeast(if (value > 0) 0.06f else 0f))
                .background(color = color, shape = shapes.medium)
        )
    }
}

@Composable
private fun LegendDot(
    color: Color,
    modifier: Modifier = Modifier
) {
    Spacer(
        modifier
            .size(10.dp)
            .background(color = color, shape = CircleShape)
    )
}