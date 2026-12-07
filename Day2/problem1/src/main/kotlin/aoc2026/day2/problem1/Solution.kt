package aoc2026.day2.problem1

import aoc2026.util.Inputs
import aoc2026.util.Waypoints

/**
 * Day 2 — Part 1: Fulminating Farmland.
 *
 * The waypoints repeat the six colors `roygbv` and the robot starts at a red
 * one. Every character of the program names the color of the next waypoint, and
 * the robot walks forward to the *next* waypoint of that color. The answer is the
 * total distance travelled.
 */
object Solution {

    fun parse(lines: List<String>): String =
        lines.joinToString(separator = "") { it.trim() }.lowercase()

    fun solve(program: String): Long {
        var current = Waypoints.COLORS.first()
        var total = 0L

        for (color in program) {
            total += Waypoints.distance(current, color)
            current = color
        }

        return total
    }
}

fun main(args: Array<String>) {
    val program = Solution.parse(Inputs.load(day = 2, problem = 1, args = args))
    println(Solution.solve(program))
}
