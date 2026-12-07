package aoc2026.util

/**
 * Buttons of the Day 5 "fancy microwave".
 *
 * The screen starts at 0 and every button transforms the displayed number. The
 * parsing and the exact button semantics are shared by both puzzles of the day.
 */
object Microwave {

    /** Screens wider than four digits are not allowed by the fancy microwave. */
    const val FOUR_DIGIT_LIMIT = 9999L

    sealed interface Button {
        fun apply(value: Long): Long
    }

    /** `[A]`: appends the digit(s) of `A` (replacing a leading 0). */
    data class Append(val digits: String) : Button {
        override fun apply(value: Long): Long = value * POW10 + digits.toLong()

        private val POW10: Long = (1..digits.length).fold(1L) { acc, _ -> acc * 10 }
    }

    /** `[*A]`: multiplies by `A`. */
    data class Multiply(val factor: Long) : Button {
        override fun apply(value: Long): Long = value * factor
    }

    /** `[/A]`: divides by `A`, rounding down. */
    data class Divide(val divisor: Long) : Button {
        override fun apply(value: Long): Long = value / divisor
    }

    /** `[A->B]`: replaces every occurrence of digit `A` with digit `B`. */
    data class Replace(val from: Char, val to: Char) : Button {
        override fun apply(value: Long): Long =
            value.toString().replace(from, to).toLong()
    }

    /** `[oct]`: decimal number formed by the octal digits of the value. */
    object Octal : Button {
        override fun apply(value: Long): Long = value.toString(8).toLong()
    }

    /** `[bksp]`: drops the rightmost digit (a single digit becomes 0). */
    object Backspace : Button {
        override fun apply(value: Long): Long = if (value < 10) 0 else value / 10
    }

    private val BUTTON = Regex("""\[([^\]]+)]""")

    fun parse(lines: List<String>): List<Button> =
        BUTTON.findAll(lines.joinToString(separator = " "))
            .map { it.groupValues[1].trim() }
            .map(::parseButton)
            .toList()

    /**
     * Presses [button] on [value], honouring the display width limit: if the
     * result would need more digits than allowed, the button does nothing.
     */
    fun applyCapped(
        button: Button,
        value: Long,
        limit: Long = FOUR_DIGIT_LIMIT,
    ): Long {
        val result = button.apply(value)
        return if (result > limit) value else result
    }

    private fun parseButton(token: String): Button = when {
        token == "oct" -> Octal
        token == "bksp" -> Backspace
        token.startsWith("*") -> Multiply(token.removePrefix("*").toLong())
        token.startsWith("/") -> Divide(token.removePrefix("/").toLong())
        "->" in token -> {
            val (from, to) = token.split("->")
            Replace(from.single(), to.single())
        }
        else -> Append(token)
    }
}
