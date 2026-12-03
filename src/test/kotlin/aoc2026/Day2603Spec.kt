// Copy to src/test/kotlin/aoc2026/Day26NNSpec.kt and replace NN.
package aoc2026

import common.exampleLines
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day2603Spec : FunSpec({
    val example1 = """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
    """.exampleLines()

    val example30 = """
        #####
        #####
        #####
        #####
        #####
    """.exampleLines()

    test("part 1 example 1") {
        Day2603.part1(example1) shouldBe 1
    }

    test("part 1 example 30") {
        Day2603.part1(example30) shouldBe 30
    }
})
