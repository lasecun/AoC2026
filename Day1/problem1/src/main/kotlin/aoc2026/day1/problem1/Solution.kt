package aoc2026.day1.problem1

import aoc2026.util.Inputs
import aoc2026.util.mostCommon
import aoc2026.util.product

/**
 * Day 1 — Part 1: Dusty Shed.
 *
 * The Elves have a list with the ID of every container in the shed and need the
 * IDs of the three most common container types. The answer is the product of
 * those three IDs.
 */
object Solution {

    fun parse(lines: List<String>): List<Long> =
        lines.asSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { it.toLong() }
            .toList()

    fun solve(ids: List<Long>): Long = ids.mostCommon(3).product()
}

fun main(args: Array<String>) {
    val ids = Solution.parse(Inputs.load(day = 1, problem = 1, args = args))
    println(Solution.solve(ids))
}
