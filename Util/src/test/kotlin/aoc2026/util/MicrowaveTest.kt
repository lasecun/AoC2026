package aoc2026.util

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class MicrowaveTest {

    @Test
    fun `append replaces a leading zero`() {
        assertEquals(3L, Microwave.Append("3").apply(0))
        assertEquals(33L, Microwave.Append("3").apply(3))
        assertEquals(1234L, Microwave.Append("34").apply(12))
    }

    @Test
    fun `multiply and divide follow the statement`() {
        assertEquals(1353L, Microwave.Multiply(11).apply(123))
        assertEquals(16L, Microwave.Divide(7).apply(118))
        assertEquals(2L, Microwave.Divide(7).apply(16))
    }

    @Test
    fun `replace substitutes every occurrence`() {
        assertEquals(808L, Microwave.Replace('1', '8').apply(101))
        assertEquals(8L, Microwave.Replace('0', '8').apply(0))
        assertEquals(0L, Microwave.Replace('1', '0').apply(101))
    }

    @Test
    fun `octal and backspace`() {
        assertEquals(173L, Microwave.Octal.apply(123))
        assertEquals(255L, Microwave.Octal.apply(173))
        assertEquals(2L, Microwave.Backspace.apply(26))
        assertEquals(0L, Microwave.Backspace.apply(2))
        assertEquals(0L, Microwave.Backspace.apply(0))
    }

    @Test
    fun `parse understands every button kind`() {
        val buttons = Microwave.parse(listOf("[7] [*3] [/4] [2->5] [oct] [bksp]"))

        assertEquals(
            listOf(
                Microwave.Append("7"),
                Microwave.Multiply(3),
                Microwave.Divide(4),
                Microwave.Replace('2', '5'),
                Microwave.Octal,
                Microwave.Backspace,
            ),
            buttons,
        )
    }

    @Test
    fun `parse accepts buttons spread over several lines`() {
        assertEquals(
            Microwave.parse(listOf("[9] [*9] [/2] [1->9] [oct] [bksp]")),
            Microwave.parse(listOf("[9] [*9]", "[/2] [1->9]", "[oct] [bksp]")),
        )
    }

    @Test
    fun `applyCapped ignores buttons that overflow the four digit screen`() {
        assertEquals(8192L, Microwave.applyCapped(Microwave.Multiply(2), 4096))
        assertEquals(8192L, Microwave.applyCapped(Microwave.Multiply(2), 8192))
        assertEquals(6561L, Microwave.applyCapped(Microwave.Multiply(9), 6561))
        assertEquals(9999L, Microwave.applyCapped(Microwave.Append("9"), 999))
        // 9999 -> 99999 would be five digits.
        assertEquals(9999L, Microwave.applyCapped(Microwave.Append("9"), 9999))
    }

    @Test
    fun `four digit limit is 9999`() {
        assertTrue(Microwave.FOUR_DIGIT_LIMIT == 9999L)
    }
}
