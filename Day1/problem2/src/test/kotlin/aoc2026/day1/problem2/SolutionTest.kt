package aoc2026.day1.problem2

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
    fun `example gives 193050`() {
        val ids = Solution.parse(exampleLines)

        assertEquals(193050L, Solution.solve(ids))
    }

    @Test
    fun `parse skips blank lines and trims whitespace`() {
        val ids = Solution.parse(listOf(" 57 ", "", "57", "   ", "43"))

        assertEquals(listOf(57L, 57L, 43L), ids)
    }

    @Test
    fun `ids that appear once are picked first`() {
        assertEquals(2L * 3L * 4L, Solution.solve(listOf(9L, 9L, 9L, 8L, 8L, 8L, 2L, 3L, 4L)))
    }
}
