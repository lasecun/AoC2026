package aoc2026.util

/**
 * A point in a 2D integer coordinate system.
 *
 * Coordinates use [Long] to avoid overflow in puzzles with large numbers.
 */
data class Point(val x: Long, val y: Long) {

    operator fun plus(other: Point): Point = Point(x + other.x, y + other.y)

    operator fun minus(other: Point): Point = Point(x - other.x, y - other.y)

    operator fun times(factor: Long): Point = Point(x * factor, y * factor)

    /** Exact midpoint between this point and [other], or `null` if it is not an integer point. */
    fun midpointOrNull(other: Point): Point? {
        val sumX = x + other.x
        val sumY = y + other.y
        if (sumX % 2L != 0L || sumY % 2L != 0L) return null
        return Point(sumX / 2, sumY / 2)
    }

    /** Exact midpoint between this point and [other]; fails if it is not an integer point. */
    fun midpoint(other: Point): Point =
        midpointOrNull(other) ?: error("There is no exact midpoint between $this and $other")

    companion object {
        fun of(x: Int, y: Int): Point = Point(x.toLong(), y.toLong())
    }
}
