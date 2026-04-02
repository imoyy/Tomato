package org.nsh07.pomodoro.data

data class PeriodComparison(
    val labels: List<String> = emptyList(),
    val currentValues: List<Long> = emptyList(),
    val previousValues: List<Long> = emptyList()
) {
    val currentTotal: Long =
        currentValues.sum()

    val previousTotal: Long =
        previousValues.sum()

    val totalDelta: Long =
        currentTotal - previousTotal

    val currentAverage: Long
        get() = currentValues.averageOrZero()

    val previousAverage: Long
        get() = previousValues.averageOrZero()

    val averageDelta: Long
        get() = currentAverage - previousAverage
}

private fun List<Long>.averageOrZero(): Long = if (isEmpty()) 0L else sum() / size
