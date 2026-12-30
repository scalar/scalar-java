@file:JvmName("Utils")

package com.scalar.api.core

import com.scalar.api.core.http.Headers
import com.scalar.api.errors.ScalarInvalidDataException
import com.scalar.api.errors.ScalarIoException
import com.scalar.api.errors.ScalarTimeoutException
import java.net.URLEncoder
import java.util.Collections
import java.util.SortedMap
import java.util.SortedSet
import java.util.concurrent.CompletableFuture
import java.util.concurrent.locks.Lock

/**
 * Percent-encodes a cookie parameter's value as `encodeURIComponent` does.
 *
 * Cookie pairs share one `Cookie` header, so a raw `;` in a value (end-user input, as often as not)
 * would end the pair and add a cookie of its own — the client's session cookie among them. Every
 * character outside the unreserved set is encoded, which covers `;`, `,`, whitespace, quotes,
 * backslashes and control characters.
 */
@JvmSynthetic
internal fun encodeCookieValue(value: String): String =
    URLEncoder.encode(value, "UTF-8")
        .replace("+", "%20")
        .replace("%21", "!")
        .replace("%27", "'")
        .replace("%28", "(")
        .replace("%29", ")")
        .replace("%7E", "~")

@JvmSynthetic
internal fun <T : Any> T?.getOrThrow(name: String): T =
    this ?: throw ScalarInvalidDataException("`${name}` is not present")

@JvmSynthetic
internal fun <T> List<T>.toImmutable(): List<T> =
    if (isEmpty()) Collections.emptyList() else Collections.unmodifiableList(toList())

@JvmSynthetic
internal fun <V : Comparable<V>> SortedSet<V>.toImmutable(): SortedSet<V> =
    if (isEmpty()) Collections.emptySortedSet()
    else Collections.unmodifiableSortedSet(toSortedSet(comparator() ?: Comparator.naturalOrder()))

@JvmSynthetic
internal fun <K, V> Map<K, V>.toImmutable(): Map<K, V> =
    if (isEmpty()) immutableEmptyMap() else Collections.unmodifiableMap(toMap())

@JvmSynthetic internal fun <K, V> immutableEmptyMap(): Map<K, V> = Collections.emptyMap()

@JvmSynthetic
internal fun <K : Comparable<K>, V> SortedMap<K, V>.toImmutable(): SortedMap<K, V> =
    if (isEmpty()) Collections.emptySortedMap()
    else Collections.unmodifiableSortedMap(toSortedMap(comparator()))

/**
 * Returns all elements that yield the largest value for the given function, or an empty list if
 * there are zero elements.
 *
 * This is similar to [Sequence.maxByOrNull] except it returns _all_ elements that yield the largest
 * value; not just the first one.
 */
@JvmSynthetic
internal fun <T, R : Comparable<R>> Sequence<T>.allMaxBy(selector: (T) -> R): List<T> {
    var maxValue: R? = null
    val maxElements = mutableListOf<T>()

    val iterator = iterator()
    while (iterator.hasNext()) {
        val element = iterator.next()
        val value = selector(element)
        if (maxValue == null || value > maxValue) {
            maxValue = value
            maxElements.clear()
            maxElements.add(element)
        } else if (value == maxValue) {
            maxElements.add(element)
        }
    }

    return maxElements
}

/**
 * Returns whether [this] is equal to [other].
 *
 * This differs from [Object.equals] because it also deeply equates arrays based on their contents,
 * even when there are arrays directly nested within other arrays.
 */
@JvmSynthetic
internal infix fun Any?.contentEquals(other: Any?): Boolean =
    arrayOf(this).contentDeepEquals(arrayOf(other))

/**
 * Returns a hash of the given sequence of [values].
 *
 * This differs from [java.util.Objects.hash] because it also deeply hashes arrays based on their
 * contents, even when there are arrays directly nested within other arrays.
 */
@JvmSynthetic internal fun contentHash(vararg values: Any?): Int = values.contentDeepHashCode()

/**
 * Returns a [String] representation of [this].
 *
 * This differs from [Object.toString] because it also deeply stringifies arrays based on their
 * contents, even when there are arrays directly nested within other arrays.
 */
@JvmSynthetic
internal fun Any?.contentToString(): String {
    var string = arrayOf(this).contentDeepToString()
    if (string.startsWith('[')) {
        string = string.substring(1)
    }
    if (string.endsWith(']')) {
        string = string.substring(0, string.length - 1)
    }
    return string
}

/** The first value of the header [name], throwing when the headers do not carry it. */
@JvmSynthetic
internal fun Headers.getRequiredHeader(name: String): String =
    values(name).firstOrNull() ?: throw ScalarInvalidDataException("Could not find $name header")

internal interface Enum

/**
 * Executes the given [action] while holding the lock, returning a [CompletableFuture] with the
 * result.
 *
 * @param action The asynchronous action to execute while holding the lock
 * @return A [CompletableFuture] that completes with the result of the action
 */
@JvmSynthetic
internal fun <T> Lock.withLockAsync(action: () -> CompletableFuture<T>): CompletableFuture<T> {
    lock()
    val future =
        try {
            action()
        } catch (e: Throwable) {
            unlock()
            throw e
        }
    future.whenComplete { _, _ -> unlock() }
    return future
}

/**
 * Whether [error], or one of its first causes, is a timeout: one the SDK already classified, a
 * connect, read or write that ran out ([java.net.SocketTimeoutException]), or OkHttp's whole-call
 * timeout, the [java.io.InterruptedIOException] it reports as `timeout`. A caller's own cancel is
 * none of these: OkHttp reports one as `Canceled`, and an interrupted thread as `interrupted`.
 *
 * The JDK types are spelled out rather than imported: a brand named `Socket` makes the SDK's own
 * timeout exception `SocketTimeoutException`, and the two imports would clash.
 */
@JvmSynthetic
internal fun isTimeout(error: Throwable): Boolean =
    generateSequence(error) { it.cause }
        .take(8)
        .any {
            it is ScalarTimeoutException ||
                it is java.net.SocketTimeoutException ||
                (it is java.io.InterruptedIOException && it.message == "timeout")
        }

/**
 * The SDK's exception for an IO failure: a [ScalarTimeoutException] with [timeoutMessage] when
 * [error] is a timeout ([isTimeout]), and a plain [ScalarIoException] with [message] otherwise. An
 * [error] that already is the SDK's timeout exception goes on as it is rather than wrapped in a
 * second.
 */
@JvmSynthetic
internal fun ioFailure(
    message: String,
    timeoutMessage: String,
    error: Throwable,
): ScalarIoException =
    if (error is ScalarTimeoutException) error
    else if (isTimeout(error)) ScalarTimeoutException(timeoutMessage, error)
    else ScalarIoException(message, error)

/**
 * A [ScalarTimeoutException], for a flow that decided on its own that it timed out. A factory
 * rather than the constructor so a file that imports `java.net.SocketTimeoutException` need not
 * import the SDK's timeout exception too, which a brand named `Socket` would make the same name.
 */
@JvmSynthetic
internal fun timeoutFailure(message: String, cause: Throwable?): ScalarIoException =
    ScalarTimeoutException(message, cause)
