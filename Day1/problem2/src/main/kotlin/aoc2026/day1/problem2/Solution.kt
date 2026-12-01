package aoc2026.day1.problem2

import aoc2026.util.Inputs
import aoc2026.util.leastCommon
import aoc2026.util.product

/**
 * Day 1 — Part 2: Dusty Shed.
 *
 * The remaining three container types (thingamabobs, thingamajigs and screws)
 * are the rarest ones, so the Elves need the three least common IDs. The answer
 * is the product of those three IDs.
 */
object Solution {

    fun parse(lines: List<String>): List<Long> =
        lines.asSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { it.toLong() }
            .toList()

    fun solve(ids: List<Long>): Long = ids.leastCommon(3).product()
}

fun main(args: Array<String>) {
    val ids = Solution.parse(Inputs.load(day = 1, problem = 2, args = args))
    println(Solution.solve(ids))
}
