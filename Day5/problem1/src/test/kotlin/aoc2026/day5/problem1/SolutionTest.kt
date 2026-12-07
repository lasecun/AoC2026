package aoc2026.day5.problem1

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SolutionTest {

    private val exampleButtons = Solution.parse(
        listOf("[9] [*9] [/2] [1->9] [oct] [bksp]"),
    )

    @Test
    fun `example sums to 4268`() {
        assertEquals(4268L, Solution.solve(exampleButtons))
    }

    @Test
    fun `reachable set matches the statement`() {
        val reachable = mutableSetOf(0L)
        var frontier: Set<Long> = setOf(0L)
        repeat(3) {
            val next = frontier.flatMap { value -> exampleButtons.map { it.apply(value) } }.toSet()
            reachable += next
            frontier = next
        }

        val expected = setOf(
            0L, 1L, 2L, 4L, 5L, 8L, 9L, 11L, 13L, 36L, 40L, 49L, 81L, 89L, 99L,
            119L, 121L, 143L, 729L, 819L, 891L, 999L,
        )
        assertEquals(expected, reachable)
    }

    @Test
    fun `button behaviours follow the statement`() {
        assertEquals(3L, Solution.Append("3").apply(0))
        assertEquals(33L, Solution.Append("3").apply(3))
        assertEquals(1353L, Solution.Multiply(11).apply(123))
        assertEquals(16L, Solution.Divide(7).apply(118))
        assertEquals(2L, Solution.Divide(7).apply(16))
        assertEquals(808L, Solution.Replace('1', '8').apply(101))
        assertEquals(8L, Solution.Replace('0', '8').apply(0))
        assertEquals(173L, Solution.Octal.apply(123))
        assertEquals(255L, Solution.Octal.apply(173))
        assertEquals(2L, Solution.Backspace.apply(26))
        assertEquals(0L, Solution.Backspace.apply(2))
        assertEquals(0L, Solution.Backspace.apply(0))
    }

    @Test
    fun `parse understands every button kind`() {
        val buttons = Solution.parse(listOf("[7] [*3] [/4] [2->5] [oct] [bksp]"))

        assertEquals(6, buttons.size)
        assertTrue(buttons[0] is Solution.Append)
        assertTrue(buttons[1] is Solution.Multiply)
        assertTrue(buttons[2] is Solution.Divide)
        assertTrue(buttons[3] is Solution.Replace)
        assertTrue(buttons[4] is Solution.Octal)
        assertTrue(buttons[5] is Solution.Backspace)
    }

    @Test
    fun `parse works with buttons spread over several lines`() {
        assertEquals(
            Solution.parse(listOf("[9] [*9] [/2] [1->9] [oct] [bksp]")),
            Solution.parse(listOf("[9] [*9]", "[/2] [1->9]", "[oct] [bksp]")),
        )
    }

    @Test
    fun `zero presses reach only zero`() {
        assertEquals(0L, Solution.solve(exampleButtons, presses = 0))
    }

    @Test
    fun `multiplying zero keeps it zero`() {
        assertEquals(0L, Solution.solve(listOf(Solution.Multiply(11)), presses = 3))
    }
}
