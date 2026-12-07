package aoc2026.day3.problem2

import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {

    private fun grid(vararg rows: String): List<String> = rows.toList()

    @Test
    fun `example 3x3 grid of trees contains 6 squares`() {
        val map = grid(
            "#..#..#",
            ".......",
            ".......",
            "#..#..#",
            ".......",
            ".......",
            "#..#..#",
        )

        assertEquals(6L, Solution.solve(map))
    }

    @Test
    fun `rotated diamond is a square`() {
        val map = grid(
            ".#.",
            "#.#",
            ".#.",
        )

        assertEquals(1L, Solution.solve(map))
    }

    @Test
    fun `non-square parallelogram is not counted`() {
        val map = grid(
            "#..",
            "##.",
            ".#.",
        )

        assertEquals(0L, Solution.solve(map))
    }

    @Test
    fun `example with only rotated squares gives 6`() {
        val map = grid(
            "..#....",
            "....#..",
            ".#....#",
            "...#...",
            "#....#.",
            "..#....",
            "....#..",
        )

        assertEquals(6L, Solution.solve(map))
    }

    @Test
    fun `example asymmetric map gives 5`() {
        val map = grid(
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#",
        )

        assertEquals(5L, Solution.solve(map))
    }

    @Test
    fun `full seven by seven map gives 196`() {
        val map = grid(*Array(7) { "#######" })

        assertEquals(196L, Solution.solve(map))
    }

    @Test
    fun `part one examples still hold`() {
        assertEquals(
            1L,
            Solution.solve(
                grid(
                    "#...#",
                    ".....",
                    ".....",
                    ".....",
                    "#...#",
                ),
            ),
        )
        assertEquals(50L, Solution.solve(grid(*Array(5) { "#####" })))
    }

    @Test
    fun `empty map has no squares`() {
        assertEquals(0L, Solution.solve(emptyList()))
    }

    @Test
    fun `parse skips blank lines, trims and pads short rows`() {
        assertEquals(listOf("#"), Solution.parse(listOf(" # ", "", "")))
    }
}
