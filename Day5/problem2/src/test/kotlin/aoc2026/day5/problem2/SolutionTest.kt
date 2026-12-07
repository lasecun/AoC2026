package aoc2026.day5.problem2

import aoc2026.util.Microwave
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SolutionTest {

    private val exampleButtons = Solution.parse(
        listOf("[9] [*9] [/2] [1->9] [oct] [bksp]"),
    )

    @Test
    fun `example sums to 35332647`() {
        assertEquals(35332647L, Solution.solve(exampleButtons))
    }

    @Test
    fun `example reaches 8040 distinct values`() {
        assertEquals(8040, Solution.reachable(exampleButtons).size)
    }

    @Test
    fun `values stay within the four digit screen`() {
        val reachable = Solution.reachable(Solution.parse(listOf("[9] [*9]")))

        assertTrue(reachable.all { it in 0..9999 })
        assertTrue(6561L in reachable)
        assertFalse(59049L in reachable)
    }

    @Test
    fun `appending digits stops at four digits`() {
        val reachable = Solution.reachable(Solution.parse(listOf("[9]")))

        assertEquals(setOf(0L, 9L, 99L, 999L, 9999L), reachable)
    }

    @Test
    fun `an overflowing press does nothing`() {
        // Only 1 and *2: powers of two up to 8192, then 16384 would overflow.
        val reachable = Solution.reachable(
            listOf(Microwave.Append("1"), Microwave.Multiply(2)),
        )

        assertTrue(8192L in reachable)
        assertFalse(16384L in reachable)
    }

    @Test
    fun `multiplying zero keeps it zero`() {
        assertEquals(0L, Solution.solve(listOf(Microwave.Multiply(11))))
    }

    @Test
    fun `only zero is reachable with no useful buttons`() {
        assertEquals(setOf(0L), Solution.reachable(listOf(Microwave.Multiply(5))))
    }
}
