// Copy to src/main/kotlin/aoc2026/Day26NN.kt, replace NN, then add Day26NN to days2026.
package aoc2026

import common.Day
import common.combinations
import kotlin.sequences.contains

object Day2603 : Day {
    override val day = 3

    override fun part1(input: List<String>): Any? {
        val rowPairs = input.map { row ->
            row.mapIndexed { colIndex, value -> if (value == '#') colIndex else -1 }
                .filter { it != -1 }
                .combinations(2)
                .map { Pair(it[0], it[1]) }
        }

        return rowPairs.mapIndexed { rowIndex, sequence ->
            sequence.count { pair ->
                val distance = pair.second - pair.first
                if (rowIndex + distance < rowPairs.size) rowPairs[rowIndex + distance].contains(pair) else false
            }
        }.sum()
    }

    data class Coord(val row: Int, val col: Int) : Comparable<Coord> {
        override fun compareTo(other: Coord): Int =
            if (this.row == other.row) this.col - other.col else this.row - other.row
    }
    data class CoordPair(val a: Coord, val b: Coord)

    override fun part2(input: List<String>): Any? {
        val locations = input.flatMapIndexed { rowIndex, row ->
            row.mapIndexed { colIndex, value -> if (value == '#') Coord(rowIndex, colIndex) else Coord(-1, -1) }
            .filter { it.row != -1 }
        }.toSortedSet()

        val locationPairs = locations.combinations(2).map { CoordPair(it[0], it[1]) }

        fun testSquareLocations(pair: CoordPair): Boolean {
            val rowDiff = pair.b.row - pair.a.row
            val colDiff = pair.b.col - pair.a.col

            return if (colDiff < 0 || rowDiff < 0) false
            else (locations.contains(Coord(pair.a.row + colDiff, pair.a.col - rowDiff)) &&
                    locations.contains(Coord(pair.b.row + colDiff, pair.b.col - rowDiff))).also {
                        if (it) println("found (${pair.a.row}, ${pair.a.col}) - (${pair.b.row}, ${pair.b.col}) - (${pair.a.row + colDiff}, ${pair.a.col - rowDiff}) - (${pair.b.row + colDiff}, ${pair.b.col - rowDiff})") }
        }

        return locationPairs.count { pair -> testSquareLocations(pair) }
    }
}
