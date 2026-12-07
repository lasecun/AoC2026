package aoc2026.util

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class WaypointsTest {

    @Test
    fun `colors are the six waypoint colors in order`() {
        assertEquals("roygbv", Waypoints.COLORS)
    }

    @Test
    fun `indexOf maps each color to its position`() {
        assertEquals(0, Waypoints.indexOf('r'))
        assertEquals(1, Waypoints.indexOf('o'))
        assertEquals(2, Waypoints.indexOf('y'))
        assertEquals(3, Waypoints.indexOf('g'))
        assertEquals(4, Waypoints.indexOf('b'))
        assertEquals(5, Waypoints.indexOf('v'))
    }

    @Test
    fun `unknown colors are rejected`() {
        assertFailsWith<IllegalArgumentException> { Waypoints.indexOf('x') }
        assertFailsWith<IllegalArgumentException> { Waypoints.distance('r', 'x') }
    }

    @Test
    fun `moving to the next color costs one`() {
        assertEquals(1, Waypoints.distance('r', 'o'))
        assertEquals(1, Waypoints.distance('o', 'y'))
        assertEquals(1, Waypoints.distance('v', 'r'))
    }

    @Test
    fun `moving to the same color costs a full cycle`() {
        assertEquals(6, Waypoints.distance('r', 'r'))
        assertEquals(6, Waypoints.distance('b', 'b'))
    }

    @Test
    fun `moving to a closer color always goes forward`() {
        assertEquals(5, Waypoints.distance('o', 'r'))
        assertEquals(5, Waypoints.distance('v', 'b'))
        assertEquals(4, Waypoints.distance('r', 'b'))
    }
}
