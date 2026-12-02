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

    // override fun part2(input: List<String>): Any? = TODO()
}
