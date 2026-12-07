package aoc2026.day3.problem2

import aoc2026.util.Inputs

/**
 * Day 3 — Part 2: Foggy Forest.
 *
 * Squares may be rotated, so the four corners only have to form a square, not
 * an axis-aligned one. For every ordered pair of trees taken as one side, the
 * other two corners follow from a 90° rotation; a square is found four times
 * (once per directed side), hence the final division by four.
 */
object Solution {

    /**
     * Reads the map, dropping blank lines and padding short rows with ground so
     * the grid is rectangular (trailing dots are easy to lose when copying).
     */
    fun parse(lines: List<String>): List<String> {
        val rows = lines.map { it.trim() }.filter { it.isNotEmpty() }
        if (rows.isEmpty()) return rows

        val width = rows.maxOf { it.length }
        return rows.map { it.padEnd(width, '.') }
    }

    fun solve(grid: List<String>): Long {
        if (grid.isEmpty()) return 0

        val height = grid.size
        val width = grid[0].length
        val trees = ArrayList<Int>()
        val lookup = HashSet<Long>()

        for (row in 0 until height) {
            for (column in 0 until width) {
                if (grid[row][column] == '#') {
                    trees.add(row * width + column)
                    lookup.add(key(row, column, width))
                }
            }
        }

        var detections = 0L
        for (first in trees) {
            val row1 = first / width
            val column1 = first % width
            for (second in trees) {
                if (first == second) continue

                val row2 = second / width
                val column2 = second % width
                val deltaRow = row2 - row1
                val deltaColumn = column2 - column1

                // Rotate the side 90° to get the offsets of the other corners.
                val offsetRow = -deltaColumn
                val offsetColumn = deltaRow

                val row3 = row1 + offsetRow
                val column3 = column1 + offsetColumn
                val row4 = row2 + offsetRow
                val column4 = column2 + offsetColumn

                if (row3 !in 0 until height || column3 !in 0 until width) continue
                if (row4 !in 0 until height || column4 !in 0 until width) continue
                if (lookup.contains(key(row3, column3, width)) && lookup.contains(key(row4, column4, width))) {
                    detections++
                }
            }
        }

        return detections / 4
    }

    private fun key(row: Int, column: Int, width: Int): Long = row.toLong() * width + column
}

fun main(args: Array<String>) {
    val grid = Solution.parse(Inputs.load(day = 3, problem = 2, args = args))
    println(Solution.solve(grid))
}
