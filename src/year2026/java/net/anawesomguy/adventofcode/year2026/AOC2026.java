package net.anawesomguy.adventofcode.year2026;

import net.anawesomguy.adventofcode.AdventOfCode;
import net.anawesomguy.adventofcode.AdventYear;

@AdventYear(year = AOC2026.YEAR, puzzleClasses = {}, searchPackage = true)
public final class AOC2026 implements AdventOfCode.Annotated {
    public static final int YEAR = 2026;

    static void main() {
        // AdventOfCode.main();
        AdventOfCode.solveAndSubmit(Day2.class, false);
        AdventOfCode.solvePuzzleWithInput(Day2.class, "roygbvroygbvroygbv");
    }
}