package net.anawesomguy.adventofcode

import it.unimi.dsi.fastutil.ints.IntIntImmutablePair
import it.unimi.dsi.fastutil.ints.IntIntPair
import it.unimi.dsi.fastutil.longs.LongLongImmutablePair
import it.unimi.dsi.fastutil.longs.LongLongPair
import it.unimi.dsi.fastutil.objects.ObjectObjectImmutablePair
import java.util.function.Function

inline fun <A, B> it.unimi.dsi.fastutil.Pair<A, B>.toKotlin(): Pair<A, B> = Pair(left(), right())

inline fun <T, R> toKotlin(function: Function<T, R>): (T) -> R = { t -> function.apply(t) }
inline fun <A, B> Pair<A, B>.toFastutil(): it.unimi.dsi.fastutil.Pair<A, B> = ObjectObjectImmutablePair(first, second)
inline fun Pair<Int, Int>.toFastutil(): IntIntPair = IntIntImmutablePair(first, second)
inline fun Pair<Long, Long>.toFastutil(): LongLongPair = LongLongImmutablePair(first, second)

inline fun <A1, A2, B> Pair<A1, B>.mapFirst(mapper: (A1) -> A2): Pair<A2, B> = Pair(mapper(first), second)
inline fun <A, B1, B2> Pair<A, B1>.mapSecond(mapper: (B1) -> B2): Pair<A, B2> = Pair(first, mapper(second))
inline fun <A1, A2, B1, B2> Pair<A1, B1>.map(firstMapper: (A1) -> A2, secondMapper: (B1) -> B2): Pair<A2, B2> =
    Pair(firstMapper(first), secondMapper(second))
inline fun <T, R> Pair<T, T>.map(mapper: (T) -> R): Pair<R, R> = Pair(mapper(first), mapper(second))

inline fun <T, R> ((T) -> R).memoize(): (T) -> R {
    val cache = hashMapOf<T, R>()
    return { cache.getOrPut(it) { this(it) } }
}

inline fun Boolean.toInt() = if (this) 1 else 0

inline fun <T> Collection<T>.mapToIntArray(mapper: (T) -> Int): IntArray {
    val a = IntArray(size)
    var i = 0
    for (item in this)
        a[i++] = mapper(item)
    return a
}

inline fun <T> Collection<T>.mapToLongArray(mapper: (T) -> Long): LongArray {
    val a = LongArray(size)
    var i = 0
    for (item in this)
        a[i++] = mapper(item)
    return a
}

fun CharSequence.splitToPair(delimiter: String): Pair<String, String> {
    val index = indexOf(delimiter)
    return if (index == -1)
        Pair(toString(), "")
    else
        Pair(substring(0, index), substring(index + delimiter.length))
}

fun CharSequence.mapToBoolean(trueChar: Char): BooleanArray {
    var n = length
    val b = BooleanArray(n)
    while (n-- > 0)
        b[n] = get(n) == trueChar
    return b
}