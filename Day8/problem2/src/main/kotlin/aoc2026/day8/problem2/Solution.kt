package aoc2026.day8.problem2

import aoc2026.util.Inputs
import kotlin.math.sqrt

/** Seed and the window of the extended string that contains the password. */
data class PuzzleInput(val seed: String, val start: Long, val length: Int)

/**
 * Day 8 — Part 2: Word Pass, with the security update.
 *
 * The starting position is 100,000,000,000,000 positions further away, so the
 * extended string is far too large to build (roughly 10^14 letters). Instead,
 * every character is located by descending through the extension steps:
 *
 * - `S(n) = S(n-1) + reverse(S(n-1)[n-1 .. 2n-2])`
 * - If the position falls in `S(n-1)`, the step is reduced; the descent jumps
 *   directly to the smallest step whose string covers the position, skipping
 *   millions of steps at once.
 * - If it falls in the appended block, it maps back to a mirrored position in
 *   `S(n-1)`.
 *
 * Each character only touches a handful of steps, so the whole password is
 * computed almost instantly.
 */
object Solution {

    /** Security update of part 2. */
    const val START_OFFSET = 100_000_000_000_000L

    fun parse(lines: List<String>): PuzzleInput {
        val fields = lines.asSequence()
            .mapNotNull { line ->
                val separator = line.indexOf(':')
                if (separator == -1) null
                else line.substring(0, separator).trim() to line.substring(separator + 1).trim()
            }
            .toMap()

        val seed = fields["Seed"] ?: error("Missing 'Seed' field")
        val start = fields["Password start"]?.toLongOrNull()
            ?: error("Missing or invalid 'Password start' field")
        val length = fields["Password length"]?.toIntOrNull()
            ?: error("Missing or invalid 'Password length' field")

        require(seed.isNotEmpty()) { "Seed must not be empty" }
        require(start >= 1) { "Password start must be at least 1" }
        require(length >= 0) { "Password length must not be negative" }

        return PuzzleInput(seed, start, length)
    }

    fun solve(input: PuzzleInput): String =
        password(input.seed, input.start + START_OFFSET, input.length)

    /** Reads `length` letters starting at `start` (1-based) from the extended string. */
    fun password(seed: String, start: Long, length: Int): String {
        if (length == 0) return ""

        val required = start + length - 1
        val finalStep = stepsForLength(seed.length, required)

        return buildString(length) {
            for (index in 0 until length) {
                append(charAt(seed, finalStep, start - 1 + index))
            }
        }
    }

    /** Length of the string after [steps] extension steps. */
    private fun lengthAfter(seedLength: Int, steps: Long): Long =
        seedLength + steps * (steps + 1) / 2

    /** Smallest number of steps whose string has at least [required] letters. */
    private fun stepsForLength(seedLength: Int, required: Long): Long {
        if (required <= seedLength) return 0

        val target = 2 * (required - seedLength)
        var steps = ((sqrt(1.0 + 4.0 * target) - 1.0) / 2.0).toLong()
        while (lengthAfter(seedLength, steps) < required) steps++
        while (steps > 0 && lengthAfter(seedLength, steps - 1) >= required) steps--
        return steps
    }

    /** Smallest number of steps whose string is strictly longer than [position]. */
    private fun stepCovering(seedLength: Int, position: Long): Long {
        if (position < seedLength) return 0

        val target = 2 * (position - seedLength)
        var steps = ((sqrt(1.0 + 4.0 * target) - 1.0) / 2.0).toLong()
        while (steps * (steps + 1) <= target) steps++
        while (steps > 0 && (steps - 1) * steps > target) steps--
        return steps
    }

    /** Character at 0-based [position] of the string after [step] extension steps. */
    private fun charAt(seed: String, step: Long, position: Long): Char {
        var currentStep = step
        var currentPosition = position

        while (currentStep > 0) {
            val previousLength = lengthAfter(seed.length, currentStep - 1)

            if (currentPosition < previousLength) {
                // The position belongs to an earlier string: skip every step that
                // still covers it instead of walking back one by one.
                currentStep = stepCovering(seed.length, currentPosition)
            } else {
                // The position is inside the block appended at this step:
                // block[j] = previous[2*step - 2 - j]
                val offset = currentPosition - previousLength
                currentPosition = 2 * currentStep - 2 - offset
                currentStep--
            }
        }

        return seed[currentPosition.toInt()]
    }
}

fun main(args: Array<String>) {
    val input = Solution.parse(Inputs.load(day = 8, problem = 2, args = args))
    println(Solution.solve(input))
}
