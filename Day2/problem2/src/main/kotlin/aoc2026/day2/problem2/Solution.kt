package aoc2026.day2.problem2

import aoc2026.util.Inputs
import aoc2026.util.Waypoints

/**
 * Day 2 — Part 2: Fulminating Farmland.
 *
 * The Elves cannot type new instructions, only rearrange the existing ones. To
 * maximize the distance travelled, every step uses whichever remaining color
 * makes the robot move furthest from its current waypoint.
 */
object Solution {

    fun parse(lines: List<String>): String =
        lines.joinToString(separator = "") { it.trim() }.lowercase()

    fun solve(program: String): Long {
        val colors = Waypoints.COLORS
        val remaining = IntArray(colors.length)
        for (color in program) remaining[Waypoints.indexOf(color)]++

        var current = colors.first()
        var total = 0L

        repeat(program.length) {
            var bestColor = current
            var bestDistance = 0

            for ((index, count) in remaining.withIndex()) {
                if (count == 0) continue
                val color = colors[index]
                val distance = Waypoints.distance(current, color)
                if (distance > bestDistance) {
                    bestDistance = distance
                    bestColor = color
                }
            }

            total += bestDistance
            remaining[Waypoints.indexOf(bestColor)]--
            current = bestColor
        }

        return total
    }
}

fun main(args: Array<String>) {
    val program = Solution.parse(Inputs.load(day = 2, problem = 2, args = args))
    println(Solution.solve(program))
}
