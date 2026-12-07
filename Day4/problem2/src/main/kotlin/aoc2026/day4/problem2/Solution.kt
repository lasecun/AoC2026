package aoc2026.day4.problem2

import aoc2026.util.Inputs

/**
 * Day 4 — Part 2: Perilous Pier.
 *
 * The document is not a list of barcodes: removing the stray newlines leaves a
 * single, very long barcode. As in part 1, the cheapest instruction list is the
 * smallest period compatible with every known color.
 */
object Solution {

    /** Joins every line into the single barcode, ignoring blank lines. */
    fun parse(lines: List<String>): String =
        lines.joinToString(separator = "") { it.trim() }.lowercase()

    fun solve(barcode: String): Int {
        if (barcode.isEmpty()) return 0

        for (period in 1..barcode.length) {
            if (fitsPeriod(barcode, period)) return period
        }
        return barcode.length
    }

    private fun fitsPeriod(barcode: String, period: Int): Boolean {
        val slot = CharArray(period)
        for ((index, color) in barcode.withIndex()) {
            if (color == '?') continue

            val position = index % period
            if (slot[position] == '\u0000') {
                slot[position] = color
            } else if (slot[position] != color) {
                return false
            }
        }
        return true
    }
}

fun main(args: Array<String>) {
    val barcode = Solution.parse(Inputs.load(day = 4, problem = 2, args = args))
    println(Solution.solve(barcode))
}
