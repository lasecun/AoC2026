package aoc2026.day8.problem1

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SolutionTest {

    @Test
    fun `example gives dceacbed`() {
        val input = Solution.parse(
            listOf(
                "Seed: abcde",
                "Password start: 60",
                "Password length: 8",
            )
        )

        assertEquals("dceacbed", Solution.solve(input))
    }

    @Test
    fun `extension matches the statement steps`() {
        assertEquals("abcde", Solution.extend("abcde", 5))
        assertEquals("abcdea", Solution.extend("abcde", 6))
        assertEquals("abcdeacb", Solution.extend("abcde", 7))
        assertEquals("abcdeacb", Solution.extend("abcde", 8))
        assertEquals("abcdeacbedc", Solution.extend("abcde", 9))
        assertEquals("abcdeacbedccaedebcae", Solution.extend("abcde", 20))
    }

    @Test
    fun `short window inside the seed does not extend it`() {
        val input = PuzzleInput(seed = "abcdef", start = 2, length = 3)

        assertEquals("bcd", Solution.solve(input))
    }

    @Test
    fun `window that needs exactly one step`() {
        val input = PuzzleInput(seed = "abcde", start = 6, length = 1)

        assertEquals("a", Solution.solve(input))
    }

    @Test
    fun `field names are parsed case sensitively and trimmed`() {
        val parsed = Solution.parse(
            listOf(
                "  Seed:   qsjd  ",
                "Password start:  7",
                "Password length: 2",
            )
        )

        assertEquals(PuzzleInput("qsjd", 7, 2), parsed)
    }

    @Test
    fun `missing fields are rejected`() {
        assertFailsWith<IllegalStateException> {
            Solution.parse(listOf("Seed: abc"))
        }
    }

    @Test
    fun `impossible extension step is detected`() {
        assertFailsWith<IllegalStateException> { Solution.extend("a", 100) }
    }
}
