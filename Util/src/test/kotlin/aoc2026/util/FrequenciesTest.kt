package aoc2026.util

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FrequenciesTest {

    @Test
    fun `counts every distinct value`() {
        val frequencies = listOf("a", "b", "a", "c", "a", "b").frequencies()

        assertEquals(mapOf("a" to 3, "b" to 2, "c" to 1), frequencies)
    }

    @Test
    fun `empty collection has no frequencies`() {
        assertEquals(emptyMap<String, Int>(), emptyList<String>().frequencies())
    }

    @Test
    fun `most common returns values ordered by frequency`() {
        val values = listOf(1, 2, 3, 1, 2, 1)

        assertEquals(listOf(1, 2), values.mostCommon(2))
    }

    @Test
    fun `ties keep first appearance order`() {
        val values = listOf(9, 4, 9, 4, 7)

        // 9 and 4 both appear twice; 9 appeared first.
        assertEquals(listOf(9, 4), values.mostCommon(2))
    }

    @Test
    fun `asking for more values than distinct ones returns them all`() {
        val values = listOf(5, 5, 8)

        assertEquals(listOf(5, 8), values.mostCommon(10))
    }

    @Test
    fun `negative n is rejected`() {
        assertFailsWith<IllegalArgumentException> { listOf(1, 2, 3).mostCommon(-1) }
        assertFailsWith<IllegalArgumentException> { listOf(1, 2, 3).leastCommon(-1) }
    }

    @Test
    fun `least common returns values ordered by frequency`() {
        val values = listOf(1, 2, 3, 1, 2, 1)

        assertEquals(listOf(3, 2), values.leastCommon(2))
    }

    @Test
    fun `least common ties keep first appearance order`() {
        val values = listOf(7, 4, 7, 4, 9)

        // 9 appears once; 7 and 4 appear twice and 7 appeared first.
        assertEquals(listOf(9, 7, 4), values.leastCommon(3))
    }

    @Test
    fun `product multiplies longs and ints`() {
        assertEquals(24L, listOf(2L, 3L, 4L).product())
        assertEquals(24L, listOf(2, 3, 4).product())
        assertEquals(1L, emptyList<Long>().product())
    }
}
