// Copy to src/main/kotlin/aoc2026/Day26NN.kt, replace NN, then add Day26NN to days2026.
package aoc2026

import common.Day

object Day2602 : Day {
    override val day = 2

    private val moveMap = mapOf(
        'r' to "oygbvr",
        'o' to "ygbvro",
        'y' to "gbvroy",
        'g' to "bvroyg",
        'b' to "vroygb",
        'v' to "roygbv",
    )

    private tailrec fun execute(current: Char, program: List<Char>, result: Int): Int =
        if (program.isEmpty()) result
        else execute(program.first(),
            program.drop(1),
            result + moveMap[current]!!.indexOf(program.first()) + 1)

    override fun part1(input: List<String>): Any? =
        execute('r', input[0].toList(), 0)

    // This works for the full input where there are guaranteed to be at least one
    // of each character, but the unit tests fail!
    override fun part2(input: List<String>): Any? {
        val charGroups = input[0].toList().groupBy { it }
        val reordered = buildList {
            addAll(charGroups.getOrDefault('r', listOf()))
            addAll(charGroups.getOrDefault('v', listOf()))
            addAll(charGroups.getOrDefault('b', listOf()))
            addAll(charGroups.getOrDefault('g', listOf()))
            addAll(charGroups.getOrDefault('y', listOf()))
            addAll(charGroups.getOrDefault('o', listOf()))
        }
        return execute('r', reordered, 0)
    }
}
