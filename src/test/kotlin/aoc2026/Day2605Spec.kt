// Copy to src/test/kotlin/aoc2026/Day26NNSpec.kt and replace NN.
package aoc2026

import common.exampleLines
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day2605Spec : FunSpec({
    val example1 = """
        [9] [*9] [/2] [1->9] [oct] [bksp]
    """.trimIndent().exampleLines()

    test("part 1 example") {
        Day2605.part1(example1) shouldBe 4268
    }

    test("part 2 example") {
        Day2605.part2(example1) shouldBe 35332647
    }
})
