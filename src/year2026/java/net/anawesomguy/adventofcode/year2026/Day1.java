package net.anawesomguy.adventofcode.year2026;

import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import net.anawesomguy.adventofcode.AdventDay;
import net.anawesomguy.adventofcode.InvalidInputException;
import net.anawesomguy.adventofcode.Puzzle;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Comparator;

@AdventDay(day = 1)
public final class Day1 implements Puzzle {
    private Int2IntMap frequencies;

    @Override
    public void input(@NotNull String input) throws InvalidInputException {
        this.frequencies = Arrays.stream(input.split("\n"))
                                 .mapToInt(Integer::parseInt)
                                 .collect(Int2IntOpenHashMap::new,
                                          (m, value) -> m.mergeInt(value, 1, Integer::sum),
                                          Int2IntMap::putAll);
    }

    @Override
    public long solvePart1() {
        return this.frequencies.int2IntEntrySet()
                               .stream()
                               .sorted(Comparator.comparingInt(Int2IntMap.Entry::getIntValue).reversed())
                               .mapToInt(Int2IntMap.Entry::getIntKey)
                               .limit(3)
                               .reduce(1, Day1::mul);
    }

    @Override
    public long solvePart2() {
        return this.frequencies.int2IntEntrySet()
                               .stream()
                               .sorted(Comparator.comparingInt(Int2IntMap.Entry::getIntValue))
                               .mapToInt(Int2IntMap.Entry::getIntKey)
                               .limit(3)
                               .reduce(1, Day1::mul);
    }

    private static int mul(int i1, int i2) {
        return i1 * i2;
    }
}
