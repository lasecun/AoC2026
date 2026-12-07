package aoc2026.day2.problem2

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SolutionTest {

    @Test
    fun `example rybryb is rearranged to rrbbyy for 32`() {
        assertEquals(32L, Solution.solve("rybryb"))
    }

    @Test
    fun `example vrvbvg gives 33`() {
        assertEquals(33L, Solution.solve("vrvbvg"))
    }

    @Test
    fun `example groovyyoyo gives 55`() {
        assertEquals(55L, Solution.solve("groovyyoyo"))
    }

    @Test
    fun `example roygbvroygbvroygbv gives 103`() {
        assertEquals(103L, Solution.solve("roygbvroygbvroygbv"))
    }

    @Test
    fun `rearranging keeps the instruction counts`() {
        // Every step goes as far as possible, so a whole cycle is near-optimal.
        assertEquals(6L, Solution.solve("r"))
        assertEquals(12L, Solution.solve("rr"))
        assertEquals(1L, Solution.solve("o"))
    }

    @Test
    fun `empty program travels no distance`() {
        assertEquals(0L, Solution.solve(""))
    }

    @Test
    fun `parse joins lines, trims whitespace and lowercases`() {
        assertEquals("rybryb", Solution.parse(listOf(" RYB", "", "ryb  ")))
    }

    @Test
    fun `unknown color is rejected`() {
        assertFailsWith<IllegalArgumentException> { Solution.solve("rx") }
    }
}
