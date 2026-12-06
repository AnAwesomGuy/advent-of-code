package net.anawesomguy.adventofcode.year2026;

import net.anawesomguy.adventofcode.AdventOfCode;
import net.anawesomguy.adventofcode.AdventYear;

@AdventYear(year = AoC2026.YEAR, puzzleClasses = {}, searchPackage = true)
public final class AoC2026 implements AdventOfCode.Annotated {
    public static final int YEAR = 2026;

    static void main() {
        // AdventOfCode.main();
        AdventOfCode.solvePuzzleWithInput(Day5.class, """
            [9] [*9] [/2] [1->9] [oct] [bksp]""");
        AdventOfCode.getInputAndSolve(Day5.class);
    }
}