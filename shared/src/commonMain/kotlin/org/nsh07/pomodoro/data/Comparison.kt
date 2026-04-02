package org.nsh07.pomodoro.data

data class WeekOverWeekComparison(
    val labels: List<String> = List(7) { "" },
    val currentWeekValues: List<Long> = List(7) { 0L },
    val previousWeekValues: List<Long> = List(7) { 0L }
) {
    val currentTotalFocus: Long =
        currentWeekValues.sum()

    val previousTotalFocus: Long =
        previousWeekValues.sum()

    val totalDelta: Long =
        currentTotalFocus - previousTotalFocus

    val currentAverageFocus: Long
        get() = currentWeekValues.averageOrZero()

    val previousAverageFocus: Long
        get() = previousWeekValues.averageOrZero()

    val averageDelta: Long
        get() = currentAverageFocus - previousAverageFocus
}

private fun List<Long>.averageOrZero(): Long = if (isEmpty()) 0L else sum() / size
