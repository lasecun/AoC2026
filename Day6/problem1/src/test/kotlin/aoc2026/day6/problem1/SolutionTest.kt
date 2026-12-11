package aoc2026.day6.problem1

import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {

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
    fun `example has light 6 in the middle`() {
        assertEquals(6L, Solution.solve(Solution.parse(example)))
    }

    @Test
    fun `parse builds undirected connections and ignores blank lines`() {
        val grid = Solution.parse(listOf("", " 1 - 2 , 3 ", "4-3", "2-4", "   "))

        assertEquals(setOf(2L, 3L), grid.adjacency[1L])
        assertEquals(setOf(1L, 4L), grid.adjacency[2L])
        assertEquals(setOf(1L, 4L), grid.adjacency[3L])
        assertEquals(setOf(2L, 3L), grid.adjacency[4L])
    }

    @Test
    fun `reversed and duplicated connections do not change the answer`() {
        val lines = example + listOf("9-6", "1-4", "7-8", "3-8")
        assertEquals(6L, Solution.solve(Solution.parse(lines)))
    }

    @Test
    fun `a single light is its own middle`() {
        assertEquals(42L, Solution.solve(Solution.parse(listOf("42"))))
    }

    @Test
    fun `remapped IDs keep the same layout`() {
        val mapping = (1..9).associate { it to 100L + it }
        val remapped = example.map { line ->
            val (left, right) = line.split('-', limit = 2)
            val from = mapping.getValue(left.trim().toInt())
            val to = right.split(',').joinToString(",") {
                mapping.getValue(it.trim().toInt()).toString()
            }
            "$from-$to"
        }

        assertEquals(106L, Solution.solve(Solution.parse(remapped)))
    }
}
