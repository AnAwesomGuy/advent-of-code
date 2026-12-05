package net.anawesomguy.adventofcode.year2026;

import net.anawesomguy.adventofcode.AdventDay;
import net.anawesomguy.adventofcode.InvalidInputException;
import net.anawesomguy.adventofcode.Puzzle;
import org.jetbrains.annotations.NotNull;

@AdventDay(day = 3)
public final class Day3 implements Puzzle {
    // 2d array, where true means there is a tree there
    private boolean[][] map;

    @Override
    public void input(@NotNull String singleLine) throws InvalidInputException {
        String[] lines = singleLine.split("\n");
        this.map = new boolean[lines.length][lines[0].length()];
        for (int i = 0; i < lines.length; i++) {
            String s = lines[i];
            for (int j = 0; j < s.length(); j++)
                this.map[i][j] = (s.charAt(j) == '#');
        }
    }

    @Override
    public long solvePart1() {
        long result = 0L;
        for (int i = 0, length1 = this.map.length - 1; i < length1; i++) {
            boolean[] row = this.map[i];
            for (int j = 0; j < row.length - 1; j++) {
                if (!row[j])
                    continue;
                int i1 = i + 1, j1 = j + 1;
                while (i1 <= length1 && j1 < row.length) {
                    // this iterates in a staircase pattern (like this where the - (i1 j1) is iterated over and # is at i j)
                    // .....
                    // #....
                    // .-...
                    // ..-..
                    // ...-.
                    // every iteration, if it finds a tree there, it checks the 2 other corners and increments result if they both have trees
                    // so ig this is like n^3 time but whatever it's very fast anyway
                    if (row[j1] && this.map[i1][j1] && this.map[i1][j])
                        result++;
                    i1++;
                    j1++;
                }
            }
        }
        return result;
    }

    @Override
    public long solvePart2() {
        /* EXAMPLES (for reference):
        ......
        ..#...
        .....#
        ......
        .#....
        ....#.
        i=1 j=2
        i2=2 j2=5
        target corners: _i=4 _j=1 and _i=5 _j=4

        ...#..
        ......
        #.....
        .....#
        ......
        ..#...
        i=1 j=1
        i2=3 j2=5
        target corners: _i=0 _j=4 and _i=4 _j=2
        shortOffset = 2, longOffset = 3
        */

        boolean[][] map = this.map;
        long result = 0L;
        for (int i = 0, length1 = map.length - 1; i < length1; i++) {
            boolean[] row = map[i];
            int rowLength1 = row.length - 1;
            for (int j = 0; j < rowLength1; j++) {
                if (!row[j])
                    continue;
                // i j is upper left corner
                int i2 = i + 1, j1 = j + 1;
                while (i2 <= length1 && j1 <= rowLength1) {
                    // this iterates like this (where the - (i2 j2) is iterated over and # is at i j)
                    // .....
                    // #....
                    // .----
                    // ..---
                    // ...--
                    // if it finds a tree in that area, it is either the upper right corner or the lower right corner
                    // if a tree is found in that area it does some bounds check then checks if
                    //   there is a tree in the other 2 corners, which is calculated based on the distance from i j and i2 j2
                    // like n^4 time or something but still runs in <15ms on my machine so *shrug*
                    for (int j2 = j1; j2 <= rowLength1; j2++) {
                        if (!map[i2][j2])
                            continue;

                        int offsetI = i2 - i, offsetJ = j2 - j;
                        // check for i2 j2 as upper right corner
                        if (j >= offsetI && i + offsetJ <= length1 && i2 + offsetJ <= length1 // bounds checks
                            && map[i + offsetJ][j - offsetI] && map[i2 + offsetJ][j2 - offsetI]) {
                            // System.out.printf("corners:%ni=%d j=%d%ni=%d j=%d%ni=%d j=%d%ni=%d j=%d%n",
                            //                   i, j, i2, j2, i + offsetJ, j - offsetI, i2 + offsetJ, j2 - offsetI);
                            result++;
                        }

                        // check for i2 j2 as lower right corner
                        if ((offsetJ - offsetI) % 2 == 0 /*&& (offsetJ + offsetI) % 2 == 0*/) { // guaranteed to be true
                            // offsets derived from me drawing a square on a graphing paper lol
                            int shortOffset = (offsetJ - offsetI) / 2;
                            int longOffset = (offsetJ + offsetI) / 2;
                            if (i >= shortOffset && i + longOffset <= length1
                                && map[i - shortOffset][j + longOffset] && map[i + longOffset][j + shortOffset]) {
                                // System.out.printf("corners:%ni=%d j=%d%ni=%d j=%d%ni=%d j=%d%ni=%d j=%d%n",
                                //                   i, j, i2, j2, i - shortOffset, j + longOffset, i + longOffset, j + shortOffset);
                                result++;
                            }
                        }
                    }
                    i2++;
                    j1++;
                }
            }
        }
        return result;
    }
}
