package aoc2026.day2.problem1

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SolutionTest {

    @Test
    fun `example program obbvb gives 16`() {
        assertEquals(16L, Solution.solve("obbvb"))
    }

    @Test
    fun `single full cycle roygbv gives 11`() {
        assertEquals(11L, Solution.solve("roygbv"))
    }

    @Test
    fun `reverse order vbgyor gives 30`() {
        assertEquals(30L, Solution.solve("vbgyor"))
    }

    @Test
    fun `repeating the same color always moves a full cycle`() {
        assertEquals(35L, Solution.solve("vvvvvv"))
        assertEquals(36L, Solution.solve("rrrrrr"))
    }

    @Test
    fun `empty program travels no distance`() {
        assertEquals(0L, Solution.solve(""))
    }

    @Test
    fun `parse joins lines, trims whitespace and lowercases`() {
        assertEquals("obbvb", Solution.parse(listOf("  OB", "", "bvb  ")))
    }

    @Test
    fun `unknown color is rejected`() {
        assertFailsWith<IllegalArgumentException> { Solution.solve("rx") }
    }
}
