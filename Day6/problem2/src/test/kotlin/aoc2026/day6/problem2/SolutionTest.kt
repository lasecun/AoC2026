package aoc2026.day6.problem2

import aoc2026.util.GridGraph.Cell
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

    private val exampleTargets = mapOf(
        1L to Cell(11, 20),
        2L to Cell(10, 22),
        3L to Cell(12, 20),
    )

    @Test
    fun `example orients light 7 at 12,22`() {
        assertEquals(
            Cell(12, 22),
            Solution.solve(Solution.parse(example), targets = exampleTargets, targetId = 7L),
        )
    }

    @Test
    fun `translation of every target translates the result`() {
        val shiftedTargets = exampleTargets.mapValues { (_, cell) -> Cell(cell.x + 100, cell.y - 50) }

        assertEquals(
            Cell(112, -28),
            Solution.solve(Solution.parse(example), targets = shiftedTargets, targetId = 7L),
        )
    }

    @Test
    fun `flipped target orientation still places light 7 correctly`() {
        val flippedTargets = mapOf(
            1L to Cell(11, 20),
            2L to Cell(12, 18),
            3L to Cell(10, 20),
        )

        assertEquals(
            Cell(10, 18),
            Solution.solve(Solution.parse(example), targets = flippedTargets, targetId = 7L),
        )
    }
}
