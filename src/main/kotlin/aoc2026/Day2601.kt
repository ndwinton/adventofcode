// Copy to src/main/kotlin/aoc2026/Day26NN.kt, replace NN, then add Day26NN to days2026.
package aoc2026

import common.Day

object Day2601 : Day {
    override val day = 1

    override fun part1(input: List<String>): Any? {
        return input.map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .toList()
            .sortedByDescending { it.second }
            .take(3)
            .map { it.first }
            .reduce { a, b -> a * b }
    }

    override fun part2(input: List<String>): Any? {
        return input.map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .toList()
            .sortedByDescending { it.second }
            .takeLast(3)
            .map { it.first }
            .reduce { a, b -> a * b }
    }
}
