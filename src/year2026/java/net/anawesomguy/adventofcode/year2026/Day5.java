package net.anawesomguy.adventofcode.year2026;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.anawesomguy.adventofcode.AdventDay;
import net.anawesomguy.adventofcode.InvalidInputException;
import net.anawesomguy.adventofcode.Puzzle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Range;

@AdventDay(day = 5)
public final class Day5 implements Puzzle {
    private MicrowaveButton[] buttons;

    @Override
    public void input(@NotNull String input) throws InvalidInputException {
        this.buttons = Puzzle.mapTo(input.split(" "), s -> {
            char char1 = s.charAt(1);
            int endIndex = s.indexOf(']');
            if (endIndex == -1)
                throw new InvalidInputException();

            if (char1 >= '0' && char1 <= '9') {
                if (s.charAt(2) == '-' &&
                    s.charAt(4) >= '0' &&
                    s.charAt(4) <= '9' &&
                    endIndex == 5) {
                    return new ReplaceButton(char1 - '0', s.charAt(4) - '0');
                } else {
                    return new AppendButton(Integer.parseInt(s, 1, endIndex, 10));
                }
            } else if (char1 == '*') {
                return new MultiplyButton(Integer.parseInt(s, 2, endIndex, 10));
            } else if (char1 == '/') {
                return new DivideButton(Integer.parseInt(s, 2, endIndex, 10));
            } else if (char1 == 'o' && endIndex == 4) {
                return OCT;
            } else if (char1 == 'b' && endIndex == 5) {
                return BKSP;
            }
            throw new InvalidInputException();
        }, MicrowaveButton[]::new);
    }

    @Override
    public long solvePart1() {
        // TODO doesn't work :(
        IntOpenHashSet uniqueNumbers = new IntOpenHashSet(4096);
        for (MicrowaveButton button1 : this.buttons) {
            if (!button1.changesZero())
                continue; // only the append button does anything when pressed as the first button
            int digits1 = button1.push(0);
            uniqueNumbers.add(digits1);
            for (MicrowaveButton button2 : this.buttons) {
                int digits2 = button2.push(digits1);
                uniqueNumbers.add(digits2);
                for (MicrowaveButton button3 : this.buttons) {
                    uniqueNumbers.add(button3.push(digits2));
                }
            }
        }
        return uniqueNumbers.intStream().sum();
    }

    @Override
    public long solvePart2() {
        return 0;
    }

    public interface MicrowaveButton {
        /// @param current the current number
        /// @return the new number after this button has been pressed
        @Range(from = 0, to = Integer.MAX_VALUE)
        int push(@Range(from = 0, to = Integer.MAX_VALUE) int current);

        /// @return {@code this.push(0) != 0}
        default boolean changesZero() {
            return false;
        }
    }

    // only the append button does anything when pressed as the first button
    public record AppendButton(@Range(from = 0, to = 9) int n) implements MicrowaveButton {
        @Override
        public int push(int current) {
            return current * 10 + n;
        }

        public boolean changesZero() {
            return true;
        }
    }

    public record MultiplyButton(@Range(from = 1, to = Integer.MAX_VALUE) int n) implements MicrowaveButton {
        @Override
        public int push(int current) {
            return current * n;
        }
    }

    public record DivideButton(@Range(from = 1, to = Integer.MAX_VALUE) int n) implements MicrowaveButton {
        @Override
        public int push(int current) {
            return current / n;
        }
    }

    public record ReplaceButton(@Range(from = 0, to = 9) int original,
                                @Range(from = 0, to = 9) int replacement) implements MicrowaveButton {
        @Override
        public int push(int current) {
            int result = 0;
            int i = 1;
            do {
                int digit = current % 10;
                result += (digit == original ? replacement : digit) * i;
                i *= 10;
            } while ((current /= 10) != 0);
            return result;
        }

        @Override
        public boolean changesZero() {
            return original == 0;
        }
    }

    // changes digits to octal
    public static final MicrowaveButton OCT = current -> {
        int result = current % 8;
        int i = 10;
        while ((current /= 8) != 0) {
            result += (current % 8) * i;
            i *= 10;
        }
        return result;
    };
    // removes the last digit
    public static final MicrowaveButton BKSP = current -> current / 10;
}
