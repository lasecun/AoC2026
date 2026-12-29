package aoc2026.day7.problem1

import aoc2026.util.Inputs
import aoc2026.util.Point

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
 * Day 7 — Part 1: the emergency backup shovel.
 *
 * The input is a set of location instructions where each location either has
 * absolute coordinates, is an offset from another location, or is the midpoint
 * between two other locations. Only the component connected to `SHOVEL` matters.
 *
 * The solver propagates known coordinates through the constraints (in both
 * directions) until `SHOVEL` is resolved.
 */
object Solution {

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

    /**
     * Resolves the coordinates of [target] by propagating the known locations.
     *
     * Only the instructions connected to [target] are used, so the extra
     * unrelated instructions in the input cannot interfere. Every constraint is
     * applied whenever one of its members becomes known, so each relevant
     * instruction is evaluated a constant number of times: `O(n)` overall.
     */
    fun solve(instructions: List<Instruction>, target: String = "SHOVEL"): Point {
        val incident = mutableMapOf<String, MutableList<Instruction>>()
        instructions.forEach { instruction ->
            instruction.names().forEach { name ->
                incident.getOrPut(name) { mutableListOf() }.add(instruction)
            }
        }

        val relevant = connectedInstructions(incident, target)

        val known = mutableMapOf<String, Point>()
        val queue = ArrayDeque<String>()

        fun learn(name: String, position: Point) {
            val existing = known[name]
            if (existing == null) {
                known[name] = position
                queue.addLast(name)
            } else {
                check(existing == position) {
                    "Inconsistent coordinates for $name: $existing vs $position"
                }
            }
        }

        fun apply(instruction: Instruction) {
            when (instruction) {
                is AbsoluteLocation -> learn(instruction.name, instruction.position)

                is RelativeLocation -> {
                    val namePosition = known[instruction.name]
                    val referencePosition = known[instruction.reference]
                    when {
                        namePosition == null && referencePosition != null ->
                            learn(instruction.name, referencePosition + instruction.delta)

                        referencePosition == null && namePosition != null ->
                            learn(instruction.reference, namePosition - instruction.delta)
                    }
                }

                is BetweenLocation -> {
                    val namePosition = known[instruction.name]
                    val firstPosition = known[instruction.first]
                    val secondPosition = known[instruction.second]
                    when {
                        namePosition == null && firstPosition != null && secondPosition != null ->
                            firstPosition.midpointOrNull(secondPosition)
                                ?.let { learn(instruction.name, it) }

                        firstPosition == null && namePosition != null && secondPosition != null ->
                            learn(instruction.first, namePosition * 2 - secondPosition)

                        secondPosition == null && namePosition != null && firstPosition != null ->
                            learn(instruction.second, namePosition * 2 - firstPosition)
                    }
                }
            }
        }

        relevant.filterIsInstance<AbsoluteLocation>().forEach(::apply)

        while (queue.isNotEmpty()) {
            val name = queue.removeFirst()
            incident[name]?.forEach(::apply)
        }

        return known[target] ?: error("Location $target could not be determined from the input")
    }

    /**
     * All the instructions in the same connected component as [target].
     *
     * The input contains many unrelated instructions; following the links from
     * the target avoids noise (including midpoints that are not integer points).
     */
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
    val instructions = Solution.parse(Inputs.load(day = 7, problem = 1, args = args))
    val shovel = Solution.solve(instructions)
    println("${shovel.x},${shovel.y}")
}
