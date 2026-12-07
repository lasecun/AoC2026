package aoc2026.day4.problem2

import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {

    private val exampleLines = """
        rro??
        ?g
        ?g???
        ??r?????
        ??g?
        ??
        yy?v?o
        ???v
        b?g??
        ?y??v?or
        ????r?o
        ??
        ?????
        ?r??v?r
    """.trimIndent().lines()

    private val exampleBarcode =
        "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r"

    @Test
    fun `example needs 16 instructions`() {
        assertEquals(16, Solution.solve(Solution.parse(exampleLines)))
    }

    @Test
    fun `parse removes the newlines but keeps every color`() {
        assertEquals(exampleBarcode, Solution.parse(exampleLines))
    }

    @Test
    fun `lines are joined, not analysed separately`() {
        // "rr" + "rr" is rrrr, which repeats with a single instruction.
        assertEquals(1, Solution.solve(Solution.parse(listOf("rr", "rr"))))
    }

    @Test
    fun `wildcards still allow short periods`() {
        assertEquals(3, Solution.solve(Solution.parse(listOf("r?r?", "v?"))))
        assertEquals(1, Solution.solve("????"))
    }

    @Test
    fun `conflicting positions force a longer period`() {
        assertEquals(2, Solution.solve("ror"))
        assertEquals(3, Solution.solve("roor"))
        assertEquals(4, Solution.solve("rorv"))
    }

    @Test
    fun `empty document needs no instructions`() {
        assertEquals(0, Solution.solve(""))
    }

    @Test
    fun `single known color needs one instruction`() {
        assertEquals(1, Solution.solve("b"))
    }
}
