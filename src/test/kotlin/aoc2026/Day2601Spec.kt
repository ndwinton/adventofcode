// Copy to src/test/kotlin/aoc2026/Day26NNSpec.kt and replace NN.
package aoc2026

import common.exampleLines
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day2601Spec : FunSpec({
    val example = """
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
""".exampleLines()

    test("part 1 example") {
        Day2601.part1(example) shouldBe 186276
    }

    test("part 2 example") {
        Day2601.part1(example) shouldBe 193050
    }
})
