// Copy to src/test/kotlin/aoc2026/Day26NNSpec.kt and replace NN.
package aoc2026

import common.exampleLines
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day2602Spec : FunSpec({
    val example = """

""".exampleLines()

    test("part 1 examples") {
        Day2602.part1(listOf("obbvb")) shouldBe 16
        Day2602.part1(listOf("roygbv")) shouldBe 11
        Day2602.part1(listOf("vbgyor")) shouldBe 30
        Day2602.part1(listOf("vvvvvv")) shouldBe 35
    }

    test("part 2 example") {
        //Day2601.part2(example) shouldBe 193050
    }
})
