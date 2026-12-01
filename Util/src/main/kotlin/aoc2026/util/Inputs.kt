package aoc2026.util

import java.io.File

/**
 * Loads the puzzle input for a given day and problem.
 *
 * Resolution order:
 * 1. An explicit path passed as the first CLI argument.
 * 2. `Day<day>/problem<problem>/input.txt` in the working directory or any of
 *    its parents (the Gradle `run` task uses the module folder as working dir).
 * 3. `input.txt` packaged in the module resources.
 * 4. `input.example.txt` packaged in the module resources (the example from the
 *    puzzle statement), useful for local smoke tests.
 */
object Inputs {

    fun load(day: Int, problem: Int, args: Array<String> = emptyArray()): List<String> {
        args.firstOrNull()?.let { path ->
            val file = File(path)
            require(file.isFile) { "Input file not found: ${file.absolutePath}" }
            return file.readLines()
        }

        findLocalInput(day, problem)?.let { return it.readLines() }

        readResource("/input.txt")?.let { return it }

        readResource("/input.example.txt")?.let { lines ->
            System.err.println(
                "WARNING: Day$day/problem$problem/input.txt not found, using input.example.txt. " +
                    "Place your personal puzzle input in that file."
            )
            return lines
        }

        error(
            "No input found for Day$day/problem$problem. " +
                "Create Day$day/problem$problem/input.txt with your puzzle input " +
                "or run with an explicit path: -Pinput=/path/to/input.txt"
        )
    }

    private fun findLocalInput(day: Int, problem: Int): File? {
        val relativePath = "Day$day/problem$problem/input.txt"
        var directory: File? = File(System.getProperty("user.dir")).absoluteFile

        while (directory != null) {
            val candidate = File(directory, relativePath)
            if (candidate.isFile) return candidate
            directory = directory.parentFile
        }

        return null
    }

    private fun readResource(resource: String): List<String>? =
        Inputs::class.java.getResourceAsStream(resource)
            ?.bufferedReader()
            ?.use { it.readLines() }
}
