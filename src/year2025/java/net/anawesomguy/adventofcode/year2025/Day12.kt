package net.anawesomguy.adventofcode.year2025

import net.anawesomguy.adventofcode.*

@AdventDay(day = 12)
class Day12 : Puzzle.SingleLine {
    private lateinit var shapes: List<BooleanArray> // size is ALWAYS 3*3
    private lateinit var regions: List<Pair<Pair<Int, Int>, IntArray>>

    override fun input(singleLine: String) {
        val sections = singleLine.split("\n\n")
        shapes = sections.dropLast(1).map {
            it.split('\n').drop(1).flatMap {
                it.mapToBoolean('#').asIterable() // flat map, so we get indices from x*3+y
            }.toBooleanArray()
        }
        regions = sections.last().split('\n').dropLast(1).map {
            it.splitToPair(": ").map(
                { it.splitToPair("x").map { it.toInt() } },
                { it.split(' ').mapToIntArray { it.toInt() } })
        }
    }

    override fun solvePart1(): Long {
        // naive solution, doesn't work on example input, but only on real input
        var result = 0L
        for (region in regions)
            if (region.second.sum() <= region.first.run { (first / 3) * (second / 3) })
                result++
        return result
    }

    override fun solvePart2(): Long {
        TODO("Not yet implemented")
    }
}