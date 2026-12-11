package aoc2026.day6.problem1

import aoc2026.util.GridGraph
import aoc2026.util.Inputs

/**
 * Day 6 — Part 1: Airfield Lighting.
 *
 * The manual lists the edges of an unlabeled square grid graph. [GridGraph]
 * recovers the coordinates of every light from graph distances to two corners,
 * so finding the middle light is just a lookup at the center coordinate.
 */
object Solution {

    fun parse(lines: List<String>): GridGraph = GridGraph.parse(lines)

    fun solve(grid: GridGraph): Long = grid.middleId()
}

fun main(args: Array<String>) {
    val grid = Solution.parse(Inputs.load(day = 6, problem = 1, args = args))
    println(Solution.solve(grid))
}
