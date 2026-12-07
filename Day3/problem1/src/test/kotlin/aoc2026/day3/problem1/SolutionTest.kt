package aoc2026.day3.problem1

import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {

    private fun grid(vararg rows: String): List<String> = rows.toList()

    @Test
    fun `example with four small squares and one large gives 5`() {
        val map = grid(
            "#.#.#",
            ".....",
            "#.#.#",
            ".....",
            "#.#.#",
        )

        assertEquals(5L, Solution.solve(map))
    }

    @Test
    fun `full five by five map gives 30`() {
        val map = grid(
            "#####",
            "#####",
            "#####",
            "#####",
            "#####",
        )

        assertEquals(30L, Solution.solve(map))
    }

    @Test
    fun `single unit square gives 1`() {
        assertEquals(1L, Solution.solve(grid("##", "##")))
    }

    @Test
    fun `single square at the corners of the map gives 1`() {
        val map = grid(
            "#...#",
            ".....",
            ".....",
            ".....",
            "#...#",
        )

        assertEquals(1L, Solution.solve(map))
    }

    @Test
    fun `diagonal trees do not form squares`() {
        val map = grid(
            "#..",
            ".#.",
            "..#",
        )

        assertEquals(0L, Solution.solve(map))
    }

    @Test
    fun `rectangular map counts squares too`() {
        // Two 2x2 squares side by side sharing no column.
        val map = grid(
            "##.##",
            "##.##",
        )

        assertEquals(2L, Solution.solve(map))
    }

    @Test
    fun `map wider than tall is transposed internally`() {
        val wide = grid("#####", "#####")
        val tall = grid("##", "##", "##", "##", "##")

        assertEquals(4L, Solution.solve(wide))
        assertEquals(4L, Solution.solve(tall))
    }

    @Test
    fun `parse skips blank lines and trims whitespace`() {
        assertEquals(listOf("#.", ".#"), Solution.parse(listOf(" #. ", "", ".#")))
    }

    @Test
    fun `parse pads short rows with ground`() {
        assertEquals(listOf("#.", ".#"), Solution.parse(listOf("#", "", ".#")))
    }

    @Test
    fun `empty map has no squares`() {
        assertEquals(0L, Solution.solve(emptyList()))
    }
}
