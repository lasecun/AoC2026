package aoc2026.day1.problem1

import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {

    private val exampleLines = """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
    """.trimIndent().lines()

    @Test
    fun `example gives 186276`() {
        val ids = Solution.parse(exampleLines)

        assertEquals(186276L, Solution.solve(ids))
    }

    @Test
    fun `parse skips blank lines and trims whitespace`() {
        val ids = Solution.parse(listOf(" 57 ", "", "57", "   ", "43"))

        assertEquals(listOf(57L, 57L, 43L), ids)
    }

    @Test
    fun `fewer than three distinct ids use all of them`() {
        assertEquals(27L, Solution.solve(listOf(3L, 3L, 3L, 9L, 9L, 9L)))
    }
}
