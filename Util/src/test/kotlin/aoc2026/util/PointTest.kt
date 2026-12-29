package aoc2026.util

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class PointTest {

    @Test
    fun `plus and minus move the point`() {
        val point = Point(10, 20)

        assertEquals(Point(13, 16), point + Point(3, -4))
        assertEquals(Point(7, 24), point - Point(3, -4))
    }

    @Test
    fun `times scales both coordinates`() {
        assertEquals(Point(20, -40), Point(10, -20) * 2)
    }

    @Test
    fun `midpoint is exact`() {
        assertEquals(Point(10501, 13717), Point(10379, 13888).midpoint(Point(10623, 13546)))
        assertEquals(Point(-1, 0), Point(-3, -2).midpoint(Point(1, 2)))
    }

    @Test
    fun `midpoint fails when it is not exact`() {
        assertFailsWith<IllegalStateException> { Point(0, 0).midpoint(Point(1, 0)) }
    }

    @Test
    fun `midpointOrNull returns null when it is not exact`() {
        assertEquals(null, Point(0, 0).midpointOrNull(Point(1, 0)))
        assertEquals(Point(1, 0), Point(0, 1).midpointOrNull(Point(2, -1)))
    }

    @Test
    fun `of builds a point from ints`() {
        assertEquals(Point(1, 2), Point.of(1, 2))
    }
}
