package aoc2026.day7.problem2

import aoc2026.util.Point
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SolutionTest {

    private val example = listOf(
        "A is at 10606,13707",
        "B is +17,-161 from A",
        "C is -91,+60 from D",
        "E is at 10379,13888",
        "G is +0,-0 from H",
        "SHOVEL is between F and C",
        "F is at 9960,13817",
        "D is between E and B",
    )

    @Test
    fun `example still resolves the shovel`() {
        assertEquals(Point(10185, 13797), Solution.solve(Solution.parse(example), "SHOVEL"))
    }

    @Test
    fun `degenerate midpoint cycle is solved with linear algebra`() {
        // Both midpoints only make sense if C == A == B, which simple
        // propagation cannot deduce from a single known point.
        val instructions = Solution.parse(
            listOf(
                "A is at 0,0",
                "B is between A and C",
                "A is between B and C",
            )
        )

        assertEquals(Point(0, 0), Solution.solve(instructions, "C"))
    }

    @Test
    fun `relative instructions are merged into rigid clusters`() {
        val instructions = Solution.parse(
            listOf(
                "ANCHOR is at 100,200",
                "PIVOT is +1,+1 from ANCHOR",
                "TARGET is +5,-5 from PIVOT",
            )
        )

        assertEquals(Point(106, 196), Solution.solve(instructions, "TARGET"))
    }

    @Test
    fun `midpoint between clustered and anchored locations`() {
        val instructions = Solution.parse(
            listOf(
                "LEFT is at 0,0",
                "RIGHT is +10,+20 from LEFT",
                "MID is between LEFT and RIGHT",
            )
        )

        assertEquals(Point(5, 10), Solution.solve(instructions, "MID"))
    }

    @Test
    fun `system of several midpoints is solved`() {
        // SHOVEL = mid(A, B), A = mid(E, B), E = (40, 10), B = (100, 50).
        val instructions = Solution.parse(
            listOf(
                "E is at 40,10",
                "B is at 100,50",
                "A is between E and B",
                "SHOVEL is between A and B",
            )
        )

        // A = (70,30); SHOVEL = (85,40).
        assertEquals(Point(85, 40), Solution.solve(instructions, "SHOVEL"))
    }

    @Test
    fun `parses the three kinds of instructions`() {
        val parsed = Solution.parse(
            listOf(
                "A is at 1,2",
                "B is +3,-4 from A",
                "C is between A and B",
            )
        )

        assertEquals(
            listOf(
                AbsoluteLocation("A", Point(1, 2)),
                RelativeLocation("B", Point(3, -4), "A"),
                BetweenLocation("C", "A", "B"),
            ),
            parsed,
        )
    }

    @Test
    fun `unknown target fails with a clear message`() {
        val error = assertFailsWith<IllegalStateException> {
            Solution.solve(Solution.parse(example), "MISSING")
        }

        assertEquals(true, error.message!!.contains("MISSING"))
    }

    @Test
    fun `blank lines and extra spaces are ignored`() {
        val instructions = Solution.parse(listOf("", "  A   is  at  1,2  ", "   "))

        assertEquals(listOf(AbsoluteLocation("A", Point(1, 2))), instructions)
    }
}
