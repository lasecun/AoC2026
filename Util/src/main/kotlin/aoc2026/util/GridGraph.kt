package aoc2026.util

import kotlin.math.sqrt

/**
 * An unlabeled square grid graph, as described by an Advent of Code manual.
 *
 * Vertices are light IDs; edges connect orthogonally adjacent lights. The grid
 * has no coordinates in the input, so [coordinates] recovers them by measuring
 * graph distances from two corners.
 */
data class GridGraph(val adjacency: Map<Long, Set<Long>>) {

    data class Cell(val x: Int, val y: Int)

    /** Side length of the square grid; the number of lights must be a square. */
    val side: Int = sqrt(adjacency.size.toDouble()).toInt().also { side ->
        require(side * side == adjacency.size) {
            "Expected a square grid, got ${adjacency.size} lights"
        }
    }

    /** Coordinates recovered up to a rotation/reflection of the whole grid. */
    val coordinates: Map<Long, Cell> by lazy { reconstructCoordinates() }

    /** ID of the light at the exact center of the grid. */
    fun middleId(): Long {
        if (side == 1) return adjacency.keys.first()
        require(side % 2 == 1) { "A grid with an exact middle must have odd side, got $side" }

        val middle = (side - 1) / 2
        return coordinates.entries
            .firstOrNull { it.value == Cell(middle, middle) }
            ?.key
            ?: error("No light found in the middle")
    }

    private fun reconstructCoordinates(): Map<Long, Cell> {
        if (side == 1) {
            return adjacency.keys.associateWith { Cell(0, 0) }
        }

        val corners = adjacency.filterValues { it.size == 2 }.keys
        require(corners.size == 4) { "Expected 4 corners, found ${corners.size}" }

        val start = corners.first()
        val fromStart = distances(start)
        val adjacentCorner = corners.firstOrNull {
            it != start && fromStart[it] == side - 1
        } ?: error("Could not find an adjacent corner")
        val fromAdjacent = distances(adjacentCorner)

        val result = adjacency.keys.associateWith { id ->
            val distanceFromStart = fromStart.getValue(id)
            val x = (distanceFromStart - fromAdjacent.getValue(id) + side - 1) / 2
            Cell(x, distanceFromStart - x)
        }

        require(result.values.toSet().size == adjacency.size) {
            "Recovered coordinates are not unique; the graph is not a square grid"
        }
        return result
    }

    private fun distances(start: Long): Map<Long, Int> {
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

    companion object {
        /**
         * Parses lines of the form `ID-neighbor,neighbor,...`. Connections are
         * undirected, may be listed from either endpoint, and blank lines are
         * ignored.
         */
        fun parse(lines: List<String>): GridGraph {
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

            return GridGraph(adjacency)
        }
    }
}
