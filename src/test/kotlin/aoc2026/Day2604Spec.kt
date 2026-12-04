// Copy to src/test/kotlin/aoc2026/Day26NNSpec.kt and replace NN.
package aoc2026

import common.exampleLines
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day2604Spec : FunSpec({
    val example1 = """
        rgbrgbrgbr
        ?rv
        o??v???y
        ??bg?v??
        ??b?????
        ???
    """.trimIndent().exampleLines()

    val example2 = """
        rro??
        ?g
        ?g???
        ??r?????
        ??g?
        ??
        yy?v?o
        ???v
        b?g??
        ?y??v?or
        ????r?o
        ??
        ?????
        ?r??v?r
    """.trimIndent().exampleLines()

    test("part 1 example") {
        Day2604.part1(example1) shouldBe 16
    }

    test("part 2 example") {
        Day2604.part2(example2) shouldBe 16
    }
})
