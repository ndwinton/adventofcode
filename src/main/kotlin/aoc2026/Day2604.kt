// Copy to src/main/kotlin/aoc2026/Day26NN.kt, replace NN, then add Day26NN to days2026.
package aoc2026

import common.Day

object Day2604 : Day {
    override val day = 4

    fun matches(candidate: String, target: String): Boolean {
        if (candidate.isEmpty()) return false
        val repeated = candidate.repeat(target.length).substring(0, target.length)
        return repeated.zip(target).all { it.first == it.second || it.first == '?' || it.second == '?' }
    }

    tailrec fun buildAndTest(candidates: List<String>, target: String): String {
        //println("current: $candidates, target: $target")
        if (candidates.isEmpty()) return ""

        val found = candidates.find { matches(it, target) }
        if (found != null) return found

        val nextChar = target[candidates.first().length]
        val suffixes = if (nextChar == '?') "roygbv" else "$nextChar"
        val newCandidates = candidates.flatMap { candidate -> suffixes.map { suffix -> candidate + suffix } }

        return buildAndTest(newCandidates, target)
    }

    override fun part1(input: List<String>): Any? {
        return input.map { buildAndTest(listOf(""), it) }
            .sumOf { it.length }
    }

    // This relies on the overall target being sufficiently complex to avoid
    // false positives, but good enough here!
    fun findShortestPossibleSubstring(target: String): String =
        target.mapIndexed { index, _ -> target.substring(0, index) }
            .find { str -> matches(str, target) && !str.all { it == '?' } }!!
            //.also { println(it) }!!

    override fun part2(input: List<String>): Any? =
        findShortestPossibleSubstring(input.joinToString("")).length
}
