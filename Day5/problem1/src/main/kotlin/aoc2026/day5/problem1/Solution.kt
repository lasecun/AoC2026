package aoc2026.day5.problem1

import aoc2026.util.Inputs

/**
 * Day 5 — Part 1: Rhythmic Factory.
 *
 * A fancy microwave starts at 0 and has unusual buttons. The answer is the sum
 * of every distinct value reachable with at most three button presses.
 */
object Solution {

    sealed interface Button {
        fun apply(value: Long): Long
    }

    /** `[A]`: appends the digit(s) of `A`. */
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

    fun solve(buttons: List<Button>, presses: Int = 3): Long {
        val reachable = linkedSetOf(0L)
        var frontier: Set<Long> = setOf(0L)

        repeat(presses) {
            val next = linkedSetOf<Long>()
            for (value in frontier) {
                for (button in buttons) {
                    next.add(button.apply(value))
                }
            }
            reachable.addAll(next)
            frontier = next
        }

        return reachable.sum()
    }
}

fun main(args: Array<String>) {
    val buttons = Solution.parse(Inputs.load(day = 5, problem = 1, args = args))
    println(Solution.solve(buttons))
}
