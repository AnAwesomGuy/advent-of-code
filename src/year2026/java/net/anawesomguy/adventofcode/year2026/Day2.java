package net.anawesomguy.adventofcode.year2026;

import net.anawesomguy.adventofcode.AdventDay;
import net.anawesomguy.adventofcode.InvalidInputException;
import net.anawesomguy.adventofcode.Puzzle;
import org.jetbrains.annotations.NotNull;

@AdventDay(day = 2)
public final class Day2 implements Puzzle {
    // roygbv
    private static final int WAYPOINT_COUNT = 6;

    private String robotInstructions;

    @Override
    public void input(@NotNull String singleLine) throws InvalidInputException {
        robotInstructions = singleLine;
    }

    @Override
    public long solvePart1() {
        int result = 0;
        String robotInstructions = this.robotInstructions;
        for (int i = 0; i < robotInstructions.length(); i++) {
            char c = robotInstructions.charAt(i);
            if (c == '\n')
                return result;
            int offset = colorToIndex(c);
            // strange math but it works so idrc
            int temp = ((result - offset) / WAYPOINT_COUNT) * WAYPOINT_COUNT + offset;
            result = temp <= result ? // if the next color is the same color that we're on right now
                temp + WAYPOINT_COUNT :
                temp;
        }
        return result;
    }

    @Override
    public long solvePart2() {
        // number of rs, os, ys, gs, etc
        int[] counts = new int[WAYPOINT_COUNT];

        String robotInstructions = this.robotInstructions;
        for (int i = 0; i < robotInstructions.length(); i++) {
            char c = robotInstructions.charAt(i);
            if (c == '\n')
                break;
            counts[colorToIndex(c)]++;
        }

        int result = counts[0] * WAYPOINT_COUNT; // special handling for r
        // r was already checked, check vbgyo (in that order) (it's reversed order because that get's the furthest distance)
        for (int previous = 0, cur = WAYPOINT_COUNT - 1; cur > 0; cur--) {
            if (counts[cur] > 0) {
                result += (cur > previous ? counts[cur] - 1 : counts[cur]) * WAYPOINT_COUNT + cur - previous;
                previous = cur;
            }
        }
        return result;
    }

    // roygbv
    private static int colorToIndex(char color) {
        return switch (color) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default -> throw new InvalidInputException(Character.toString(color));
        };
    }
}
