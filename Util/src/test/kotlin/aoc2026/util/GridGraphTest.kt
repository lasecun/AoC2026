package aoc2026.util

import kotlin.test.Test
import kotlin.test.assertEquals

class GridGraphTest {

    private val example = listOf(
        "7-8",
        "6-9,8",
        "1-4,6",
        "5-7,6,2",
        "9-2,4",
        "3-1",
        "8-3",
    )

    @Test
    fun `parse builds undirected connections and ignores blank lines`() {
        val grid = GridGraph.parse(listOf("", " 1 - 2 , 3 ", "4-3", "2-4", "   "))

        assertEquals(setOf(2L, 3L), grid.adjacency[1L])
        assertEquals(setOf(1L, 4L), grid.adjacency[2L])
        assertEquals(setOf(1L, 4L), grid.adjacency[3L])
        assertEquals(setOf(2L, 3L), grid.adjacency[4L])
    }

    @Test
    fun `example has light 6 in the middle`() {
        assertEquals(6L, GridGraph.parse(example).middleId())
    }

    @Test
    fun `recovered coordinates are unique and unit-spaced`() {
        val grid = GridGraph.parse(example)
        val coordinates = grid.coordinates

        assertEquals(9, coordinates.values.toSet().size)
        for ((from, neighbors) in grid.adjacency) {
            for (to in neighbors) {
                val a = coordinates.getValue(from)
                val b = coordinates.getValue(to)
                assertEquals(1, kotlin.math.abs(a.x - b.x) + kotlin.math.abs(a.y - b.y))
            }
        }
    }

    @Test
    fun `a single light is its own middle`() {
        assertEquals(42L, GridGraph.parse(listOf("42")).middleId())
    }
}
