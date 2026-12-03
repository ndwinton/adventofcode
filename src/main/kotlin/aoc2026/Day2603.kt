// Copy to src/main/kotlin/aoc2026/Day26NN.kt, replace NN, then add Day26NN to days2026.
package aoc2026

import common.Day
import common.combinations
import kotlin.sequences.contains

object Day2603 : Day {
    override val day = 3

    override fun part1(input: List<String>): Any? {
        val rowPairs = input.map { row ->
            row.mapIndexed { colIndex, value -> if (value == '#') colIndex else -1 }
                .filter { it != -1 }
                .combinations(2)
                .map { Pair(it[0], it[1]) }
        }

        return rowPairs.mapIndexed { rowIndex, sequence ->
            sequence.count { pair ->
                val distance = pair.second - pair.first
                if (rowIndex + distance < rowPairs.size) rowPairs[rowIndex + distance].contains(pair) else false
            }
        }.sum()
    }

    // override fun part2(input: List<String>): Any? = TODO()
}
