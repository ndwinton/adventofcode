// Copy to src/test/kotlin/aoc2026/Day26NNSpec.kt and replace NN.
package aoc2026

import common.exampleLines
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day2604Spec : FunSpec({
    val example = """
        rgbrgbrgbr
        ?rv
        o??v???y
        ??bg?v??
        ??b?????
        ???
    """.trimIndent().exampleLines()

    test("part 1 example") {
        Day2604.part1(example) shouldBe 16
    }

    test("part 2 example") {
        Day2604.part2(example) shouldBe 16
    }
})
