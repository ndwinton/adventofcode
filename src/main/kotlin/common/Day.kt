package common

/**
 * One day's puzzle, from 2026 onwards. Earlier years keep their own App runners.
 *
 * Implement as an `object`, add it to the year's list (e.g. `aoc2026.days2026`) and run with
 * `./gradlew run --args="2026 1"`. Return `null` from a part you haven't solved yet.
 */
interface Day {
    val day: Int
    fun part1(input: List<String>): Any?
    fun part2(input: List<String>): Any? = null
}
