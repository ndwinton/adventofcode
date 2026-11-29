package aoc

import common.Day
import common.readInputLines
import kotlin.time.measureTimedValue

/** Years using the [Day] interface. */
private val dayRegistry: Map<Int, List<Day>> = mapOf(
    2026 to aoc2026.days2026,
)

fun main(args: Array<String>) {
    val year = args.getOrNull(0)?.toIntOrNull()
    val day = args.getOrNull(1)?.toIntOrNull()
    if (year == null || day == null) return usage()

    val legacyArgs = arrayOf(day.toString())
    when (year) {
        2021 -> aoc2021.main(legacyArgs)
        2022 -> aoc2022.main(legacyArgs)
        2023 -> aoc2023.main(legacyArgs)
        2024 -> aoc2024.main(legacyArgs)
        2025 -> aoc2025.main(legacyArgs)
        else -> runDay(year, day)
    }
}

private fun runDay(year: Int, dayNum: Int) {
    val day = dayRegistry[year]?.find { it.day == dayNum }
        ?: return println("No solution registered for $year day $dayNum")
    val input = readInputLines(year, dayNum)

    listOf(day::part1, day::part2).forEachIndexed { index, part ->
        val (answer, time) = measureTimedValue { part(input) }
        if (answer != null) println("Part ${index + 1}: $answer  ($time)")
    }
}

private fun usage() = println(
    """
    Usage: ./gradlew run --args="YEAR DAY"

    Input is read from inputs/YEAR/NN.txt (NN = 2-digit day), or stdin if that file is missing.
    Fetch inputs with: scripts/fetch-input.sh YEAR DAY
    """.trimIndent()
)
