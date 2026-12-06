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

    val example2 = """
        #####
        #####
        #####
        #####
        #####
    """.exampleLines()

    val example3 = """
        ..#..
        .....
        #...#
        .....
        ..#..
    """.exampleLines()

    val example4 = """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
    """.exampleLines()

    test("part 1 example 1") {
        Day2603.part1(example1) shouldBe 1
    }

    test("part 1 example 2") {
        Day2603.part1(example2) shouldBe 30
    }

    test("part 2 example 1") {
        Day2603.part2(example1) shouldBe 5
    }

    test("part 2 example 3") {
        Day2603.part2(example3) shouldBe 1
    }

    test("part 2 example 4") {
        Day2603.part2(example4) shouldBe 196
    }
})
