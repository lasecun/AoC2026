package aoc2026.day8.problem2

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SolutionTest {

    @Test
    fun `part 2 example gives edebcaac`() {
        val input = Solution.parse(
            listOf(
                "Seed: abcde",
                "Password start: 60",
                "Password length: 8",
            )
        )

        assertEquals("edebcaac", Solution.solve(input))
    }

    @Test
    fun `part 1 window is still correct`() {
        assertEquals("dceacbed", Solution.password("abcde", 60, 8))
    }

    @Test
    fun `window inside the seed`() {
        assertEquals("abcde", Solution.password("abcde", 1, 5))
        assertEquals("bcd", Solution.password("abcde", 2, 3))
    }

    @Test
    fun `matches direct simulation for many small windows`() {
        val seeds = listOf("ab", "abc", "abcde", "qsjdpkmv")
        val starts = listOf(1L, 2L, 5L, 6L, 7L, 11L, 12L, 31L, 60L, 137L, 500L)
        val lengths = listOf(1, 4, 8)

        for (seed in seeds) {
            for (start in starts) {
                for (length in lengths) {
                    assertEquals(
                        naivePassword(seed, start, length),
                        Solution.password(seed, start, length),
                        "seed=$seed start=$start length=$length",
                    )
                }
            }
        }
    }

    @Test
    fun `first characters of the extended string`() {
        assertEquals("abcdeacbedc", (1..11).map { Solution.password("abcde", it.toLong(), 1) }.joinToString(""))
    }

    @Test
    fun `zero length is empty`() {
        assertEquals("", Solution.password("abcde", 1_000_000_000_000L, 0))
    }

    @Test
    fun `missing fields are rejected`() {
        assertFailsWith<IllegalStateException> {
            Solution.parse(listOf("Seed: abc"))
        }
    }

    /** Straightforward implementation used as an oracle for small positions. */
    private fun naivePassword(seed: String, start: Long, length: Int): String {
        val needed = start + length - 1
        val builder = StringBuilder(seed)
        var step = 1

        while (builder.length < needed) {
            val from = step - 1
            for (index in from + step - 1 downTo from) builder.append(builder[index])
            step++
        }

        val from = (start - 1).toInt()
        return builder.substring(from, from + length)
    }
}
