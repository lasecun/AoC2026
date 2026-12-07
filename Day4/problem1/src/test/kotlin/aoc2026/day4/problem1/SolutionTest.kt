package aoc2026.day4.problem1

import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {

    private val exampleLines = """
        rgbrgbrgbr
        ?rv
        o??v???y
        ??bg?v??
        ??b?????
        ???
    """.trimIndent().lines()

    @Test
    fun `example totals 16 instructions`() {
        assertEquals(16L, Solution.solve(Solution.parse(exampleLines)))
    }

    @Test
    fun `per barcode minimums from the statement`() {
        assertEquals(3, Solution.shortestInstructions("rgbrgbrgbr"))
        assertEquals(2, Solution.shortestInstructions("?rv"))
        assertEquals(5, Solution.shortestInstructions("o??v???y"))
        assertEquals(4, Solution.shortestInstructions("??bg?v??"))
        assertEquals(1, Solution.shortestInstructions("??b?????"))
        assertEquals(1, Solution.shortestInstructions("???"))
    }

    @Test
    fun `fully known barcode uses its repeated block`() {
        assertEquals(2, Solution.shortestInstructions("rororo"))
        assertEquals(2, Solution.shortestInstructions("roror"))
        assertEquals(3, Solution.shortestInstructions("royroyroy"))
    }

    @Test
    fun `wildcards never force a longer period`() {
        // "r" repeats as "rrr", which already matches r?r.
        assertEquals(1, Solution.shortestInstructions("r?r"))
        assertEquals(1, Solution.shortestInstructions("????"))
    }

    @Test
    fun `conflicting colors force a longer period`() {
        assertEquals(3, Solution.shortestInstructions("r?v"))
        assertEquals(4, Solution.shortestInstructions("?r??v??y"))
    }

    @Test
    fun `single color barcode needs one instruction`() {
        assertEquals(1, Solution.shortestInstructions("b"))
        assertEquals(1, Solution.shortestInstructions("bbbbb"))
    }

    @Test
    fun `parse skips blank lines and trims whitespace`() {
        assertEquals(listOf("?rv", "o??v"), Solution.parse(listOf(" ?rv ", "", " o??v  ")))
    }

    @Test
    fun `empty list needs no instructions`() {
        assertEquals(0L, Solution.solve(emptyList()))
    }
}
