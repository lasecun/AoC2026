package aoc2026.util

/**
 * Shared geometry for the six-colored waypoint pattern used in Day 2.
 *
 * Waypoints repeat in the fixed order `roygbv` and the robot can only move
 * forward, so the distance between two colors is the modular difference of their
 * indices (never zero: asking for the color you are already on means a full
 * cycle).
 */
object Waypoints {

    /** Waypoint colors in travel order. */
    const val COLORS = "roygbv"

    /** Index of [color] inside [COLORS]. */
    fun indexOf(color: Char): Int {
        val index = COLORS.indexOf(color)
        require(index >= 0) { "Unknown waypoint color: '$color'" }
        return index
    }

    /** Forward distance from the waypoint of color [from] to the next [to]. */
    fun distance(from: Char, to: Char): Int {
        val delta = (indexOf(to) - indexOf(from)).mod(COLORS.length)
        return if (delta == 0) COLORS.length else delta
    }
}
