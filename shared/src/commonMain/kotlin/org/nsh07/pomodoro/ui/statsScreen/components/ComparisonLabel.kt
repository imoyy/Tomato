package org.nsh07.pomodoro.ui.statsScreen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.nsh07.pomodoro.data.PeriodComparison
import org.nsh07.pomodoro.utils.millisecondsToHoursMinutes
import org.nsh07.pomodoro.utils.millisecondsToMinutes
import tomato.shared.generated.resources.Res
import tomato.shared.generated.resources.compare_with_past
import kotlin.math.abs

@Composable
fun ComparisonLabel(
    comparison: PeriodComparison,
    hoursMinutesFormat: String,
    minutesFormat: String,
    modifier: Modifier = Modifier
) {
    val previousTotal = comparison.previousTotal
    val delta = comparison.totalDelta

    val trendColor = when {
        delta > 0 -> colorScheme.primary
        delta < 0 -> colorScheme.error
        else -> colorScheme.onSurfaceVariant
    }

    val duration = abs(delta)
    val deltaText = if (duration >= 60 * 60 * 1000) {
        millisecondsToHoursMinutes(duration, hoursMinutesFormat)
    } else {
        millisecondsToMinutes(duration, minutesFormat)
    }

    val percentageChange = if (previousTotal > 0) {
        ((delta.toDouble() / previousTotal.toDouble()) * 100).toInt()
    } else null

    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.alignByBaseline()
        ) {
            Text(
                text = stringResource(Res.string.compare_with_past),
                style = typography.titleSmall,
                color = colorScheme.onSurfaceVariant,
                modifier = Modifier.alignByBaseline()
            )

            if (percentageChange != null && previousTotal > 0) {
                Text(
                    text = buildString {
                        // TODO: implement ↘ case
                        append(if (percentageChange > 0) "↗ " else "")
                        append(percentageChange)
                        append("%")
                    },
                    style = typography.labelLarge,
                    color = trendColor,
                    modifier = Modifier.alignByBaseline()
                )
            }
        }

        Text(
            text = buildString {
                append(if (delta > 0) "+" else "")
                append(deltaText)
            },
            style = typography.headlineSmall,
            color = trendColor,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.alignByBaseline()
        )
    }
}
