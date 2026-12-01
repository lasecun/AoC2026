package aoc2026.util

/** How many times each distinct value appears in the collection. */
fun <T> Iterable<T>.frequencies(): Map<T, Int> = groupingBy { it }.eachCount()

/**
 * The [n] most frequent values, most frequent first.
 *
 * Ties keep the order in which the values first appeared in the collection, which
 * makes the result deterministic.
 */
fun <T> Iterable<T>.mostCommon(n: Int): List<T> {
    require(n >= 0) { "n must be non-negative, got $n" }
    return frequencies().entries
        .sortedByDescending { it.value }
        .take(n)
        .map { it.key }
}

/**
 * The [n] least frequent values, least frequent first.
 *
 * Ties keep the order in which the values first appeared in the collection, which
 * makes the result deterministic.
 */
fun <T> Iterable<T>.leastCommon(n: Int): List<T> {
    require(n >= 0) { "n must be non-negative, got $n" }
    return frequencies().entries
        .sortedBy { it.value }
        .take(n)
        .map { it.key }
}

/** Product of all the values, using [Long] arithmetic (1 for an empty collection). */
@JvmName("productOfLongs")
fun Iterable<Long>.product(): Long = fold(1L, Long::times)

/** Product of all the values, using [Long] arithmetic (1 for an empty collection). */
@JvmName("productOfInts")
fun Iterable<Int>.product(): Long = fold(1L) { acc, value -> acc * value }
