package aoc2026.day8.problem1

import aoc2026.util.Inputs

/** Seed and the window of the extended string that contains the password. */
data class PuzzleInput(val seed: String, val start: Long, val length: Int)

/**
 * Day 8 — Part 1: Word Pass.
 *
 * Step `N` takes the `N` letters starting at the `N`th position of the current
 * string and appends them reversed. The password is then read from the extended
 * string at `start` (1-based) with the given `length`.
 */
object Solution {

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

    /** Extends [seed] with the algorithm until it has at least [minimumLength] letters. */
    fun extend(seed: String, minimumLength: Long): String {
        require(seed.isNotEmpty()) { "Seed must not be empty" }

        val builder = StringBuilder(seed)
        var step = 1

        while (builder.length < minimumLength) {
            val from = step - 1
            val endExclusive = from + step
            check(endExclusive <= builder.length) {
                "Step $step needs $endExclusive letters but only ${builder.length} are available"
            }
            for (index in endExclusive - 1 downTo from) builder.append(builder[index])
            step++
        }

        return builder.toString()
    }

    fun solve(input: PuzzleInput): String {
        val requiredLength = input.start + input.length - 1
        val extended = extend(input.seed, requiredLength)
        val from = (input.start - 1).toInt()
        return extended.substring(from, from + input.length)
    }
}

fun main(args: Array<String>) {
    val input = Solution.parse(Inputs.load(day = 8, problem = 1, args = args))
    println(Solution.solve(input))
}
