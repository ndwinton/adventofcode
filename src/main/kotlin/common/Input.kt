package common

import java.io.File
import java.io.Reader

/** Puzzle input lives in `inputs/YYYY/NN.txt` (git-ignored). Fetch it with `scripts/fetch-input.sh`. */
fun inputFile(year: Int, day: Int): File = File("inputs/$year/%02d.txt".format(day))

/** Reads the input file for the given day, or stdin if the file isn't present. */
fun inputReader(year: Int, day: Int): Reader =
    inputFile(year, day).let { if (it.exists()) it.bufferedReader() else System.`in`.bufferedReader() }

fun readInputLines(year: Int, day: Int): List<String> = inputReader(year, day).use { it.readLines() }

fun readInputText(year: Int, day: Int): String = inputReader(year, day).use { it.readText() }

/** Handy in specs: `"""…""".exampleLines()` */
fun String.exampleLines(): List<String> = trimIndent().lines()
