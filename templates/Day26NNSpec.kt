// Copy to src/test/kotlin/aoc2026/Day26NNSpec.kt and replace NN.
package aoc2026

import common.exampleLines
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day26NNSpec : FunSpec({
    val example = """
        paste example here
    """.exampleLines()

    test("part 1 example") {
        Day26NN.part1(example) shouldBe TODO()
    }
})
