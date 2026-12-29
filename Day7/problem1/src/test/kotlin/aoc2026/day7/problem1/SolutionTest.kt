package aoc2026.day7.problem1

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
    fun `example finds the shovel`() {
        assertEquals(Point(10185, 13797), Solution.solve(Solution.parse(example)))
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
    fun `relative instructions work backwards`() {
        val instructions = Solution.parse(
            listOf(
                "TARGET is -2,+8 from ANCHOR",
                "ANCHOR is at 10,10",
            )
        )

        assertEquals(Point(8, 18), Solution.solve(instructions, "TARGET"))
    }

    @Test
    fun `between works backwards from the midpoint and one end`() {
        // MID is the midpoint of LEFT and TARGET, so TARGET = 2*MID - LEFT.
        val instructions = Solution.parse(
            listOf(
                "MID is at 10,10",
                "LEFT is at 4,6",
                "MID is between LEFT and TARGET",
            )
        )

        assertEquals(Point(16, 14), Solution.solve(instructions, "TARGET"))
    }

    @Test
    fun `unrelated and inconsistent instructions are ignored`() {
        val instructions = Solution.parse(
            example + listOf(
                "DECOY is at 1,1",
                "DECOY is at 2,2",
                "ODD is at 0,0",
                "EVEN is at 1,0",
                "NOISE is between ODD and EVEN",
            )
        )

        assertEquals(Point(10185, 13797), Solution.solve(instructions))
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
