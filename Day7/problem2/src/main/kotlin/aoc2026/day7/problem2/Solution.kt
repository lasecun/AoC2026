package aoc2026.day7.problem2

import aoc2026.util.Inputs
import aoc2026.util.Point
import kotlin.math.abs
import kotlin.math.roundToLong

/** One line of the location instructions. */
sealed interface Instruction {
    val name: String
}

/** `X is at 123,456` */
data class AbsoluteLocation(override val name: String, val position: Point) : Instruction

/** `Y is -2,+8 from X` */
data class RelativeLocation(
    override val name: String,
    val delta: Point,
    val reference: String,
) : Instruction

/** `Z is between X and Y` */
data class BetweenLocation(
    override val name: String,
    val first: String,
    val second: String,
) : Instruction

/**
 * Day 7 — Part 2: the giant X.
 *
 * The instructions contain a location literally named `X` (the "giant X" the
 * barrel is buried under). Finding it is harder than part 1: simple propagation
 * stalls on cycles of midpoint constraints, so the coordinates have to be solved
 * as a linear system.
 *
 * The solver:
 * 1. Keeps only the component connected to the target.
 * 2. Merges all `from` (offset) constraints into rigid clusters with a
 *    union-find that tracks each location's offset to its cluster root.
 * 3. Turns `at` and `between` instructions into linear equations over the
 *    cluster coordinates and solves both axes with Gaussian elimination.
 */
object Solution {

    private const val EPSILON = 1e-9

    private val whitespace = Regex("""\s+""")
    private val absolutePattern = Regex("""^([A-Z]+) is at (-?\d+),(-?\d+)$""")
    private val relativePattern = Regex("""^([A-Z]+) is ([+-]?\d+),([+-]?\d+) from ([A-Z]+)$""")
    private val betweenPattern = Regex("""^([A-Z]+) is between ([A-Z]+) and ([A-Z]+)$""")

    fun parse(lines: List<String>): List<Instruction> =
        lines.asSequence()
            .map { it.trim().replace(whitespace, " ") }
            .filter { it.isNotEmpty() }
            .map(::parseLine)
            .toList()

    private fun parseLine(line: String): Instruction {
        absolutePattern.matchEntire(line)?.let { match ->
            val (name, x, y) = match.destructured
            return AbsoluteLocation(name, Point(x.toLong(), y.toLong()))
        }
        relativePattern.matchEntire(line)?.let { match ->
            val (name, dx, dy, reference) = match.destructured
            return RelativeLocation(name, Point(dx.toLong(), dy.toLong()), reference)
        }
        betweenPattern.matchEntire(line)?.let { match ->
            val (name, first, second) = match.destructured
            return BetweenLocation(name, first, second)
        }
        throw IllegalArgumentException("Cannot parse instruction: $line")
    }

    fun solve(instructions: List<Instruction>, target: String = "X"): Point {
        val incident = mutableMapOf<String, MutableList<Instruction>>()
        instructions.forEach { instruction ->
            instruction.names().forEach { name ->
                incident.getOrPut(name) { mutableListOf() }.add(instruction)
            }
        }
        val relevant = connectedInstructions(incident, target)

        val clusters = Clusters()
        relevant.filterIsInstance<RelativeLocation>().forEach { instruction ->
            clusters.union(instruction.name, instruction.reference, instruction.delta)
        }

        val clusterIndex = mutableMapOf<String, Int>()
        relevant.forEach { instruction ->
            instruction.names().forEach { name ->
                clusterIndex.getOrPut(clusters.root(name)) { clusterIndex.size }
            }
        }

        val equationsX = relevant.map { it.equation(clusters, clusterIndex) { point -> point.x } }
        val equationsY = relevant.map { it.equation(clusters, clusterIndex) { point -> point.y } }

        val solutionX = solveLinearSystem(equationsX, clusterIndex.size)
        val solutionY = solveLinearSystem(equationsY, clusterIndex.size)

        val rootIndex = clusterIndex[clusters.root(target)]
            ?: error("Location $target could not be determined from the input")
        val offset = clusters.offsetOf(target)

        return Point(
            rounded(solutionX[rootIndex] + offset.x),
            rounded(solutionY[rootIndex] + offset.y),
        )
    }

    /**
     * `AbsoluteLocation` and `BetweenLocation` become one linear equation over
     * the coordinates of the clusters (relative instructions were already folded
     * into [clusters]).
     */
    private fun Instruction.equation(
        clusters: Clusters,
        clusterIndex: Map<String, Int>,
        axis: (Point) -> Long,
    ): Equation {
        val coefficients = DoubleArray(clusterIndex.size)
        val constant: Double

        when (this) {
            is AbsoluteLocation -> {
                val offset = clusters.offsetOf(name)
                coefficients[clusterIndex.getValue(clusters.root(name))] += 1.0
                constant = (axis(position) - axis(offset)).toDouble()
            }

            is RelativeLocation -> {
                val nameOffset = clusters.offsetOf(name)
                val referenceOffset = clusters.offsetOf(reference)
                coefficients[clusterIndex.getValue(clusters.root(name))] += 1.0
                coefficients[clusterIndex.getValue(clusters.root(reference))] -= 1.0
                constant = (axis(delta) + axis(referenceOffset) - axis(nameOffset)).toDouble()
            }

            is BetweenLocation -> {
                val nameOffset = clusters.offsetOf(name)
                val firstOffset = clusters.offsetOf(first)
                val secondOffset = clusters.offsetOf(second)
                coefficients[clusterIndex.getValue(clusters.root(name))] += 2.0
                coefficients[clusterIndex.getValue(clusters.root(first))] -= 1.0
                coefficients[clusterIndex.getValue(clusters.root(second))] -= 1.0
                constant = (axis(firstOffset) + axis(secondOffset) - 2 * axis(nameOffset)).toDouble()
            }
        }

        return Equation(coefficients, constant)
    }

    private data class Equation(val coefficients: DoubleArray, val constant: Double)

    /**
     * Solves the system with Gauss-Jordan elimination on doubles (partial
     * pivoting). Free variables are set to zero; the answer is checked to be an
     * integer, so the residual is verified before rounding.
     */
    private fun solveLinearSystem(equations: List<Equation>, variableCount: Int): DoubleArray {
        val rowCount = equations.size
        val matrix = Array(rowCount) { equations[it].coefficients.copyOf() }
        val rhs = DoubleArray(rowCount) { equations[it].constant }
        val pivotColumn = IntArray(rowCount) { -1 }
        var pivotRow = 0

        for (column in 0 until variableCount) {
            if (pivotRow == rowCount) break

            var best = pivotRow
            for (row in pivotRow + 1 until rowCount) {
                if (abs(matrix[row][column]) > abs(matrix[best][column])) best = row
            }
            if (abs(matrix[best][column]) < EPSILON) continue

            val swap = matrix[pivotRow]
            matrix[pivotRow] = matrix[best]
            matrix[best] = swap
            val swapRhs = rhs[pivotRow]
            rhs[pivotRow] = rhs[best]
            rhs[best] = swapRhs

            val pivot = matrix[pivotRow][column]
            for (c in 0 until variableCount) matrix[pivotRow][c] /= pivot
            rhs[pivotRow] /= pivot

            for (row in 0 until rowCount) {
                if (row == pivotRow) continue
                val factor = matrix[row][column]
                if (abs(factor) < EPSILON) continue
                for (c in 0 until variableCount) matrix[row][c] -= factor * matrix[pivotRow][c]
                rhs[row] -= factor * rhs[pivotRow]
            }

            pivotColumn[pivotRow] = column
            pivotRow++
        }

        val solution = DoubleArray(variableCount)
        for (row in 0 until pivotRow) solution[pivotColumn[row]] = rhs[row]

        val maxResidual = equations.maxOfOrNull { equation ->
            var value = 0.0
            for (c in 0 until variableCount) value += equation.coefficients[c] * solution[c]
            abs(value - equation.constant)
        } ?: 0.0
        check(maxResidual < 1e-6) { "Linear system could not be solved (residual $maxResidual)" }

        return solution
    }

    private fun rounded(value: Double): Long {
        val result = value.roundToLong()
        check(abs(value - result) < 1e-6) { "Expected an integer coordinate, got $value" }
        return result
    }

    /**
     * Union-find over relative (`from`) instructions: every location is stored as
     * `value(root) + offset`. Locations connected by offsets end up in the same
     * rigid cluster, reducing the size of the linear system.
     */
    private class Clusters {
        private val parent = mutableMapOf<String, String>()
        private val offset = mutableMapOf<String, Point>()

        fun root(name: String): String {
            register(name)
            val parentName = parent.getValue(name)
            if (parentName == name) return name

            val rootName = root(parentName)
            offset[name] = offset.getValue(name) + offset.getValue(parentName)
            parent[name] = rootName
            return rootName
        }

        fun offsetOf(name: String): Point {
            root(name)
            return offset.getValue(name)
        }

        fun union(name: String, reference: String, delta: Point) {
            val nameRoot = root(name)
            val nameOffset = offsetOf(name)
            val referenceRoot = root(reference)
            val referenceOffset = offsetOf(reference)

            if (nameRoot == referenceRoot) {
                check(nameOffset == referenceOffset + delta) {
                    "Inconsistent relative instructions for $name and $reference"
                }
                return
            }

            parent[nameRoot] = referenceRoot
            offset[nameRoot] = referenceOffset + delta - nameOffset
        }

        private fun register(name: String) {
            parent.getOrPut(name) { name }
            offset.getOrPut(name) { Point(0, 0) }
        }
    }

    private fun connectedInstructions(
        incident: Map<String, List<Instruction>>,
        target: String,
    ): Set<Instruction> {
        val visitedNames = mutableSetOf(target)
        val connected = linkedSetOf<Instruction>()
        val pending = ArrayDeque<String>()
        pending.add(target)

        while (pending.isNotEmpty()) {
            val name = pending.removeFirst()
            incident[name].orEmpty().forEach { instruction ->
                if (connected.add(instruction)) {
                    instruction.names().forEach { member ->
                        if (visitedNames.add(member)) pending.addLast(member)
                    }
                }
            }
        }

        return connected
    }

    private fun Instruction.names(): List<String> = when (this) {
        is AbsoluteLocation -> listOf(name)
        is RelativeLocation -> listOf(name, reference)
        is BetweenLocation -> listOf(name, first, second)
    }
}

fun main(args: Array<String>) {
    val instructions = Solution.parse(Inputs.load(day = 7, problem = 2, args = args))
    val x = Solution.solve(instructions)
    println("${x.x},${x.y}")
}
