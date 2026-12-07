package aoc2026.day5.problem1

import aoc2026.util.Inputs
import aoc2026.util.Microwave

/**
 * Day 5 — Part 1: Rhythmic Factory.
 *
 * A fancy microwave starts at 0 and has unusual buttons. The answer is the sum
 * of every distinct value reachable with at most three button presses.
 */
object Solution {

    fun parse(lines: List<String>): List<Microwave.Button> = Microwave.parse(lines)

    fun solve(buttons: List<Microwave.Button>, presses: Int = 3): Long {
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
