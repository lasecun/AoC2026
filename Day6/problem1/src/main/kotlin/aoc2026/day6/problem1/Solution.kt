package aoc2026.day6.problem1

import aoc2026.util.Inputs
import kotlin.math.sqrt

/**
 * Day 6 — Part 1: Airfield Lighting.
 *
 * The manual lists the edges of an unlabeled square grid graph. To find the
 * light in the middle:
 *
 * 1. Recover the grid side `N` from the number of lights (`N²`).
 * 2. Pick a corner (a degree-2 vertex) and BFS to get distances from it.
 * 3. The opposite edge contains the two adjacent corners; pick one of them
 *    (also degree 2, at distance `N - 1`).
 * 4. Distances to both corners give each vertex's `(x, y)` coordinates:
 *    `x = (d0 - dAdjacent + N - 1) / 2` and `y = d0 - x`.
 * 5. Return the light at `((N - 1) / 2, (N - 1) / 2)`.
 */
object Solution {

    data class Grid(val adjacency: Map<Long, Set<Long>>)

    fun parse(lines: List<String>): Grid {
        val adjacency = linkedMapOf<Long, MutableSet<Long>>()

        fun node(id: Long): MutableSet<Long> = adjacency.getOrPut(id) { linkedSetOf() }

        for (raw in lines) {
            val line = raw.trim()
            if (line.isEmpty()) continue

            val dash = line.indexOf('-')
            val left = if (dash >= 0) line.substring(0, dash).trim() else line
            if (left.isEmpty()) continue

            val from = left.toLong()
            node(from)
            if (dash < 0) continue

            for (token in line.substring(dash + 1).split(',')) {
                val id = token.trim()
                if (id.isEmpty()) continue

                val to = id.toLong()
                node(to)
                adjacency.getValue(from).add(to)
                adjacency.getValue(to).add(from)
            }
        }

        return Grid(adjacency)
    }

    fun solve(grid: Grid): Long {
        val adjacency = grid.adjacency
        val side = sqrt(adjacency.size.toDouble()).toInt()
        require(side * side == adjacency.size) {
            "Expected a square grid, got ${adjacency.size} lights"
        }

        if (side == 1) return adjacency.keys.first()
        require(side % 2 == 1) { "A grid with an exact middle must have odd side, got $side" }

        val corners = adjacency
            .filterValues { it.size == 2 }
            .keys
        require(corners.size == 4) { "Expected 4 corners, found ${corners.size}" }

        val start = corners.first()
        val fromStart = distances(adjacency, start)
        val adjacentCorner = corners.firstOrNull {
            it != start && fromStart[it] == side - 1
        } ?: error("Could not find an adjacent corner")
        val fromAdjacent = distances(adjacency, adjacentCorner)

        val middle = (side - 1) / 2
        for ((id, distanceFromStart) in fromStart) {
            val x = (distanceFromStart - fromAdjacent.getValue(id) + side - 1) / 2
            val y = distanceFromStart - x
            if (x == middle && y == middle) return id
        }

        error("No light found in the middle")
    }

    private fun distances(adjacency: Map<Long, Set<Long>>, start: Long): Map<Long, Int> {
        val distance = hashMapOf(start to 0)
        val queue = ArrayDeque<Long>()
        queue.add(start)

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            val nextDistance = distance.getValue(current) + 1
            for (neighbor in adjacency.getValue(current)) {
                if (neighbor !in distance) {
                    distance[neighbor] = nextDistance
                    queue.add(neighbor)
                }
            }
        }

        return distance
    }
}

fun main(args: Array<String>) {
    val grid = Solution.parse(Inputs.load(day = 6, problem = 1, args = args))
    println(Solution.solve(grid))
}
