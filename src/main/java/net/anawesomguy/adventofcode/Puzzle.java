package net.anawesomguy.adventofcode;

import it.unimi.dsi.fastutil.chars.Char2ByteFunction;
import it.unimi.dsi.fastutil.chars.Char2IntFunction;
import it.unimi.dsi.fastutil.chars.Char2LongFunction;
import it.unimi.dsi.fastutil.chars.CharPredicate;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.UnknownNullability;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.stream.Stream;

@NotNullByDefault
public interface Puzzle {
    /**
     * @param input the puzzle input in a single string
     */
    void input(String input) throws InvalidInputException;

    /**
     * Used to run common code between both parts. Can be assumed to be called before {@link #solvePart1()} and {@link #solvePart2()}.
     */
    default void init() {
    }

    // don't feel like changing existing solutions
    @SuppressWarnings("DeprecatedIsStillUsed")
    @Deprecated
    interface LineStreamed extends Puzzle {
        @Override
        default void input(String input) throws InvalidInputException {
            input(Arrays.stream(input.split("\n")));
        }

        /**
         * @param lines a list of the lines of the puzzles input
         */
        void input(Stream<String> lines) throws InvalidInputException;
    }

    /**
     * @return the puzzle answer for part one
     */
    @Range(from = 0, to = Long.MAX_VALUE)
    long solvePart1();

    /**
     * @return the puzzle answer for part two
     */
    @Range(from = 0, to = Long.MAX_VALUE)
    long solvePart2();

    record PuzzleSupplier(int day,
                          Supplier<@Nullable Puzzle> supplier) implements Supplier<Puzzle>, Comparable<PuzzleSupplier> {
        public static final PuzzleSupplier EMPTY = unordered(() -> null);

        public static PuzzleSupplier unordered(Supplier<@Nullable Puzzle> supplier) {
            return new PuzzleSupplier(-1, supplier);
        }

        public static PuzzleSupplier from(Class<? extends Puzzle> clazz) {
            AdventDay adventDay = clazz.getAnnotation(AdventDay.class);
            return adventDay == null ?
                unordered(() -> instantiatePuzzle(clazz)) :
                new PuzzleSupplier(adventDay.day(), adventDay.exclude() ? () -> null : () -> instantiatePuzzle(clazz));
        }

        @UnknownNullability
        static Puzzle instantiatePuzzle(Class<? extends Puzzle> clazz) {
            try {
                Constructor<? extends Puzzle> constructor = clazz.getDeclaredConstructor();
                constructor.trySetAccessible();
                return constructor.newInstance();
            } catch (NoSuchMethodException e) {
                System.err.printf("Puzzle %s does not have a no-args constructor!%n", clazz.getName());
                return null;
            } catch (ReflectiveOperationException | SecurityException e) {
                System.err.printf("Error instantiating puzzle %s!%n", clazz.getName());
                return null;
            }
        }

        @Override
        @Nullable
        public Puzzle get() {
            return supplier.get();
        }

        @Override
        public int compareTo(PuzzleSupplier other) {
            return day > 0 ? Integer.compare(this.day, other.day) : 1; // unordered last
        }
    }

    // UTIL METHODS //

    static Function<String, boolean[]> toBooleanArrayMapper(char trueChar) {
        return s -> {
            int n = s.length();
            boolean[] b = new boolean[n];
            while (n-- > 0)
                b[n] = s.charAt(n) == trueChar;
            return b;
        };
    }

    static Function<String, boolean[]> toBooleanArrayMapper(CharPredicate predicate) {
        return s -> {
            int n = s.length();
            boolean[] b = new boolean[n];
            while (n-- > 0)
                b[n] = predicate.test(s.charAt(n));
            return b;
        };
    }

    static Function<String, byte[]> toByteArrayMapper(Char2ByteFunction mapper) {
        return s -> {
            int n = s.length();
            byte[] output = new byte[n];
            while (n-- > 0)
                output[n] = mapper.apply(s.charAt(n));
            return output;
        };
    }

    static Function<String, int[]> toIntArrayMapper(Char2IntFunction mapper) {
        return s -> {
            int n = s.length();
            int[] output = new int[n];
            while (n-- > 0)
                output[n] = mapper.apply(s.charAt(n));
            return output;
        };
    }

    static Function<String, long[]> toLongArrayMapper(Char2LongFunction mapper) {
        return s -> {
            int n = s.length();
            long[] output = new long[n];
            while (n-- > 0)
                output[n] = mapper.apply(s.charAt(n));
            return output;
        };
    }

    static int[] mapToInts(String[] s) {
        int n = s.length;
        int[] i = new int[n];
        while (n-- > 0)
            i[n] = Integer.parseInt(s[n]);
        return i;
    }

    static <T> T[] mapTo(String[] s, Function<String, T> mapper, IntFunction<T[]> arrayFactory) {
        int n = s.length;
        T[] t = arrayFactory.apply(n);
        while (n-- > 0)
            t[n] = mapper.apply(s[n]);
        return t;
    }
}
