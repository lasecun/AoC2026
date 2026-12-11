package aoc2026.day6.problem2

import aoc2026.util.GridGraph
import aoc2026.util.GridGraph.Cell
import aoc2026.util.Inputs

/**
 * Day 6 — Part 2: Airfield Lighting.
 *
 * The recovered grid coordinates are only defined up to a flip/rotation. The
 * known target positions of lights 1, 2 and 3 pin down one of the eight
 * symmetries of the square lattice (identity, three rotations, four flips) plus
 * a translation. Once that transform is found, it can be applied to any light.
 */
object Solution {

    val referenceTargets: Map<Long, Cell> = mapOf(
        1L to Cell(47, 30),
        2L to Cell(29, 59),
        3L to Cell(56, 35),
    )

    fun parse(lines: List<String>): GridGraph = GridGraph.parse(lines)

    fun solve(
        grid: GridGraph,
        targets: Map<Long, Cell> = referenceTargets,
        targetId: Long = 2026L,
    ): Cell {
        val coordinates = grid.coordinates
        val transform = findTransform(coordinates, targets)
        return transform(coordinates.getValue(targetId))
    }

    private fun findTransform(
        coordinates: Map<Long, Cell>,
        targets: Map<Long, Cell>,
    ): (Cell) -> Cell {
        val linearTransforms = listOf<(Cell) -> Cell>(
            { cell -> Cell(cell.x, cell.y) },
            { cell -> Cell(cell.x, -cell.y) },
            { cell -> Cell(-cell.x, cell.y) },
            { cell -> Cell(-cell.x, -cell.y) },
            { cell -> Cell(cell.y, cell.x) },
            { cell -> Cell(cell.y, -cell.x) },
            { cell -> Cell(-cell.y, cell.x) },
            { cell -> Cell(-cell.y, -cell.x) },
        )

        val (firstId, firstTarget) = targets.entries.first()
        for (linear in linearTransforms) {
            val mappedFirst = linear(coordinates.getValue(firstId))
            val translateX = firstTarget.x - mappedFirst.x
            val translateY = firstTarget.y - mappedFirst.y

            val transform: (Cell) -> Cell = { cell ->
                val mapped = linear(cell)
                Cell(mapped.x + translateX, mapped.y + translateY)
            }

            if (targets.all { (id, target) -> transform(coordinates.getValue(id)) == target }) {
                return transform
            }
        }

        error("The target coordinates do not match any flip/rotation of the grid")
    }
}

fun main(args: Array<String>) {
    val grid = Solution.parse(Inputs.load(day = 6, problem = 2, args = args))
    val coordinates = Solution.solve(grid)
    println("${coordinates.x},${coordinates.y}")
}
