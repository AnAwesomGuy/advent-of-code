package net.anawesomguy.adventofcode.year2026;

import net.anawesomguy.adventofcode.AdventDay;
import net.anawesomguy.adventofcode.InvalidInputException;
import net.anawesomguy.adventofcode.Puzzle;
import org.jetbrains.annotations.NotNull;

@AdventDay(day = 4)
public final class Day4 implements Puzzle {
    // each int array is a barcode, where the number is the index of "roygbv" or -1 for '?'
    private String input;

    @Override
    public void input(@NotNull String input) throws InvalidInputException {
        this.input = input;
    }

    @Override
    public long solvePart1() {
        long result = 0L;
        for (String s : input.split("\n"))
            result += solveBarcode(Puzzle.toByteArrayMapper(Day4::colorToIndex).apply(s));
        return result;
    }

    @Override
    public long solvePart2() {
        return solveBarcode(Puzzle.toByteArrayMapper(Day4::colorToIndex).apply(input.replace("\n", "")));
    }

    public static long solveBarcode(byte[] barcode) {
        long nanos = System.nanoTime();
        int length = barcode.length;
        byte[] copy = barcode.clone();

        // WORKS BUT FOR SOME REASON ISN'T EVEN FASTER BUT WHATEVER (need to change the 1 to 2 below)
        // len1Check:
        // {
        //     // check for same color the whole thing (1)
        //     int onlyColor = -1;
        //     for (int color : barcode) {
        //         if (color == -1)
        //             continue;
        //         if (onlyColor == -1) {
        //             onlyColor = color;
        //         } else if (onlyColor != color)
        //             break len1Check;
        //     }
        //     return 1L;
        // }

        // <8 ms for part 1 and <10 ms for part 2 (usually)
        // somehow this modifies check has literally no performance impact at all, so it's commented out
        // i would assume that copying an array would be slower than an if statement, but I guess I'm wrong

        // boolean modified = false;
        nextLength:
        for (int matchLen = 1 /* change to 2 if uncommenting the block above */; matchLen < length; matchLen++) {
            // if (modified)
                System.arraycopy(barcode, 0, copy, 0, matchLen);
            // modified = false;
            matchCheck:
            for (int i = matchLen; i < length; i += matchLen) {
                for (int j = 0; j < matchLen; j++) {
                    if (i + j >= length)
                        break matchCheck;

                    if (copy[j] == -1) {
                        copy[j] = copy[i + j];
                        // modified = true;
                        continue;
                    } else if (copy[i + j] == -1 || copy[j] == copy[i + j])
                        continue;

                    continue nextLength;
                }
            }
            return matchLen;
        }
        return length;
    }

    // roygbv?
    private static byte colorToIndex(int color) {
        return switch (color) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            case '?' -> -1;
            default -> throw new InvalidInputException(Character.toString(color));
        };
    }
}
