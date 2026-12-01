plugins {
    // Keep this version in sync with KOTLIN_VERSION below.
    kotlin("jvm") version "2.2.21" apply false
}

/** Kotlin version used for the shared test dependency. */
val kotlinVersion = "2.2.21"
val junitVersion = "5.13.4"
val javaVersion = 17

subprojects {
    repositories {
        mavenCentral()
    }

    apply(plugin = "org.jetbrains.kotlin.jvm")
    apply(plugin = "application")

    group = "aoc2026"
    version = "1.0.0"

    extensions.configure<org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension>("kotlin") {
        jvmToolchain(javaVersion)
    }

    dependencies {
        // Every problem module can use the shared helpers from :Util.
        if (project.path != ":Util") {
            add("implementation", project(":Util"))
        }

        add("testImplementation", "org.jetbrains.kotlin:kotlin-test-junit5:$kotlinVersion")
        add("testImplementation", "org.junit.jupiter:junit-jupiter:$junitVersion")
        add("testRuntimeOnly", "org.junit.platform:junit-platform-launcher")
    }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
        testLogging {
            events("passed", "skipped", "failed")
        }
    }

    // `Day1/problem1` -> main class `aoc2026.day1.problem1.SolutionKt`.
    val pathSegments = project.path.split(":").filter { it.isNotBlank() }
    if (pathSegments.size == 2) {
        val day = pathSegments[0].filter(Char::isDigit)
        val problem = pathSegments[1].filter(Char::isDigit)

        extensions.configure<org.gradle.api.plugins.JavaApplication> {
            mainClass.set("aoc2026.day$day.problem$problem.SolutionKt")
        }

        tasks.named<JavaExec>("run") {
            // Optional override: ./gradlew :Day1:problem1:run -Pinput=/path/to/input.txt
            (project.findProperty("input") as String?)?.let { args(it) }
        }
    }
}
