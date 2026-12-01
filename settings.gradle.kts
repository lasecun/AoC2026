rootProject.name = "AoC2026"

/**
 * Auto-discovery of Advent of Code modules.
 *
 * Every folder matching `Day<number>/problem<number>` is registered as a Gradle
 * subproject (e.g. `Day1/problem1` -> `:Day1:problem1`), so adding a new day only
 * requires creating the folders; no changes to this file are needed.
 */
val dayFolder = Regex("""Day\d+""")
val problemFolder = Regex("""problem\d+""")

fun String.firstNumber(): Int = Regex("""\d+""").find(this)?.value?.toInt() ?: 0

rootDir.listFiles { file -> file.isDirectory && dayFolder.matches(file.name) }
    ?.sortedBy { it.name.firstNumber() }
    ?.forEach { day ->
        day.listFiles { file -> file.isDirectory && problemFolder.matches(file.name) }
            ?.sortedBy { it.name.firstNumber() }
            ?.forEach { problem ->
                include(":${day.name}:${problem.name}")
                project(":${day.name}:${problem.name}").projectDir = problem
            }
    }

include(":Util")
