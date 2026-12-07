// Copy to src/main/kotlin/aoc2026/Day26NN.kt, replace NN, then add Day26NN to days2026.
package aoc2026

import common.Day

object Day2606 : Day {
    override val day = 6

    fun buildPairs(input: List<String>): List<Pair<Int, Int>> =
        input.flatMap { line ->
            val parts = line.split("-")
            val a = parts[0].toInt()
            parts[1].split(",")
                .flatMap { listOf(Pair(a, it.toInt()), Pair(it.toInt(), a)) }
        }

    data class Connection(val id: Int, val links: List<Int>)
    data class Node(val id: Int, val n: Int, val s: Int, val e: Int, val w: Int)

    fun buildConnections(input: List<String>): Map<Int,Connection> {
        val pairs = buildPairs(input)
        val ids = (pairs.map { it.first } + pairs.map { it.second }).toSet()

        return ids.map { id ->
            val connected = pairs.filter { it.first == id }.map { it.second }
            id to Connection(id, connected)
        }.toMap()
    }

    val NO_NODE = Node(-1, -1, -1, -1, -1)

    fun buildSides(next: Node, connections: List<Connection>): Set<Node> { return emptySet() }

    override fun part1(input: List<String>): Any? {
        val connections = buildConnections(input)

        val corners = connections.filter { it.value.links.size == 2 }.map { it.value }
        val sides = connections.filter { it.value.links.size == 3 }.map {it.value }
        val middles = connections.filter { it.value.links.size == 4 }.map { it.value }

        val topLeft = Node(corners[0].id, n = -1, s = corners[0].links[0], e = corners[0].links[1], w = -1)
        val top = buildSides(topLeft, sides + corners.drop(1))

        return 0
    }

    // override fun part2(input: List<String>): Any? = TODO()
}
