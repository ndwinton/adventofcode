// Copy to src/main/kotlin/aoc2026/Day26NN.kt, replace NN, then add Day26NN to days2026.
package aoc2026

import common.Day
import common.permutations

object Day2605 : Day {
    override val day = 5

    operator fun Regex.contains(text: CharSequence): Boolean = this.matches(text)

    fun pressButton(state: String, button: String): String {
        val safeState = if (state.isEmpty()) "0" else state

        return when (button) {
            in Regex("""\d+""") -> (safeState + button).trimStart('0')
            in Regex("""\*\d+""") -> (safeState.toInt() * button.substring(1).toInt()).toString()
            in Regex("""/\d+""") -> (safeState.toInt().div(button.substring(1).toInt())).toString()
            in Regex("""\d+->\d+""") -> {
                val parts = button.split("->")
                safeState.replace(Regex(parts[0]), parts[1]).trimStart('0')
            }
            "oct" -> safeState.toInt().toString(8)
            "bksp" -> safeState.dropLast(1)
            else -> state
        }
    }

    fun pressButtonList(list: List<String>): Int {
        val result = list.fold("0") { result, button -> pressButton(result, button) }
        return if (result.isEmpty()) 0 else result.toInt()
    }

    override fun part1(input: List<String>): Any? {
        val buttons = input[0].replace(Regex("""[\[\]]"""), "").split(" ")
        val singleValues = buttons.map { pressButtonList(listOf(it)) }
        val doubleValues = (buttons + buttons).permutations(2).map { pressButtonList(it) }
        val tripleValues = (buttons + buttons + buttons).permutations(3).map { pressButtonList(it) }
        return (singleValues + doubleValues + tripleValues).toSet().reduce { acc, i -> acc + i }
    }

    fun pressUntilExhausted(input: List<String>, seen: Set<String>): Int {
        val next = seen.flatMap { input.map { button -> pressButton(it, button) } }.filter { it.length < 5 }.toSet()
        if (next.size == seen.size) return seen.map { if (it.isEmpty()) 0 else it .toInt() }.sum()
        return pressUntilExhausted(input, next)
    }

    override fun part2(input: List<String>): Any? = pressUntilExhausted(input[0].replace(Regex("""[\[\]]"""), "").split(" "), setOf("0"))
}
