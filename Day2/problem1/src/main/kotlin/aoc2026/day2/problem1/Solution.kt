package aoc2026.day2.problem1

import aoc2026.util.Inputs

/**
 * Day 2 — Part 1: Fulminating Farmland.
 *
 * The waypoints repeat the six colors `roygbv` and the robot starts at a red
 * one. Every character of the program names the color of the next waypoint, and
 * the robot walks forward to the *next* waypoint of that color. The answer is the
 * total distance travelled.
 */
object Solution {

    /** Colors in waypoint order; the robot starts at index 0 (red). */
    private const val COLORS = "roygbv"

    fun parse(lines: List<String>): String =
        lines.joinToString(separator = "") { it.trim() }.lowercase()

    fun solve(program: String): Long {
        var current = 0
        var total = 0L

        for (color in program) {
            val target = COLORS.indexOf(color)
            require(target >= 0) { "Unknown waypoint color: '$color'" }

            // Always move forward, and a full cycle when the color does not change.
            val distance = (target - current).mod(COLORS.length).takeIf { it != 0 } ?: COLORS.length
            total += distance
            current = target
        }

        return total
    }
}

fun main(args: Array<String>) {
    val program = Solution.parse(Inputs.load(day = 2, problem = 1, args = args))
    println(Solution.solve(program))
}
