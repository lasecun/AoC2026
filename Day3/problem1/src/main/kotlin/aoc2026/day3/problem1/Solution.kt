package aoc2026.day3.problem1

import aoc2026.util.Inputs
import java.math.BigInteger

/**
 * Day 3 — Part 1: Foggy Forest.
 *
 * The map is a grid of trees (`#`) and ground (`.`). A square is grid aligned
 * and has all four corners on trees. The answer is how many such squares the map
 * contains, of any size.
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

        // Iterate pairs over the smaller dimension so the O(n²) loop stays cheap.
        val rows = if (grid.size <= grid[0].length) grid else transpose(grid)
        val width = rows[0].length
        val masks = rows.map(::toMask)

        var total = 0L
        for (top in rows.indices) {
            for (bottom in top + 1 until rows.size) {
                val side = bottom - top
                if (side >= width) continue

                // Columns where both rows have a tree; a square also needs its
                // two columns to be exactly `side` apart.
                val common = masks[top].and(masks[bottom])
                total += common.and(common.shiftRight(side)).bitCount().toLong()
            }
        }
        return total
    }

    private fun transpose(grid: List<String>): List<String> =
        List(grid[0].length) { column ->
            buildString(grid.size) {
                for (row in grid) append(row[column])
            }
        }

    /** Bit `c` is set when column `c` contains a tree. */
    private fun toMask(row: String): BigInteger {
        val bits = row.map { if (it == '#') '1' else '0' }.joinToString(separator = "")
        return BigInteger(bits.reversed(), 2)
    }
}

fun main(args: Array<String>) {
    val grid = Solution.parse(Inputs.load(day = 3, problem = 1, args = args))
    println(Solution.solve(grid))
}
