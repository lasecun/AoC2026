package aoc2026.day4.problem1

import aoc2026.util.Inputs

/**
 * Day 4 — Part 1: Perilous Pier.
 *
 * A barcode is printed by repeating an instruction list until the requested
 * length is reached. Given a pattern with known colors and `?` wildcards, the
 * cheapest instruction list has the **smallest period** compatible with every
 * known position: positions that map to the same slot of the period must be
 * the same color.
 */
object Solution {

    fun parse(lines: List<String>): List<String> =
        lines.map { it.trim() }.filter { it.isNotEmpty() }

    fun solve(barcodes: List<String>): Long = barcodes.sumOf { shortestInstructions(it).toLong() }

    /** Smallest number of instructions whose repetition matches [barcode]. */
    fun shortestInstructions(barcode: String): Int {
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
    val barcodes = Solution.parse(Inputs.load(day = 4, problem = 1, args = args))
    println(Solution.solve(barcodes))
}
