package aoc2026.day5.problem2

import aoc2026.util.Inputs
import aoc2026.util.Microwave

/**
 * Day 5 — Part 2: Rhythmic Factory.
 *
 * Without a press limit, the microwave can be used until the four-digit screen
 * can no longer change. The reachable set is the closure of 0 over the buttons,
 * where a press that would overflow the screen does nothing.
 */
object Solution {

    fun parse(lines: List<String>): List<Microwave.Button> = Microwave.parse(lines)

    fun solve(buttons: List<Microwave.Button>): Long = reachable(buttons).sum()

    /** Values reachable from 0 with any number of (non-overflowing) presses. */
    fun reachable(buttons: List<Microwave.Button>): Set<Long> {
        val limit = Microwave.FOUR_DIGIT_LIMIT
        val seen = BooleanArray(limit.toInt() + 1)
        seen[0] = true

        val reachable = linkedSetOf(0L)
        val queue = ArrayDeque<Long>()
        queue.add(0L)

        while (queue.isNotEmpty()) {
            val value = queue.removeFirst()
            for (button in buttons) {
                val next = Microwave.applyCapped(button, value)
                if (seen[next.toInt()]) continue

                seen[next.toInt()] = true
                reachable.add(next)
                queue.add(next)
            }
        }

        return reachable
    }
}

fun main(args: Array<String>) {
    val buttons = Solution.parse(Inputs.load(day = 5, problem = 2, args = args))
    println(Solution.solve(buttons))
}
