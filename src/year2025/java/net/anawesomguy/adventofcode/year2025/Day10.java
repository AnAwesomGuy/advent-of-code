package net.anawesomguy.adventofcode.year2025;

import net.anawesomguy.adventofcode.AdventDay;
import net.anawesomguy.adventofcode.InvalidInputException;
import net.anawesomguy.adventofcode.Puzzle;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Stream;

@AdventDay(day = 10)
public final class Day10 implements Puzzle.LineStreamed {
    private Machine[] machines;

    @Override
    public void input(@NotNull Stream<String> lines) throws InvalidInputException {
        machines = lines.map(Machine::fromString).toArray(Machine[]::new);
    }

    @Override
    public long solvePart1() {
        // long result = 0;
        // for (var machine : machines) {
        //     long fewest = Machine.fewestPresses(machine.lights(), machine.buttons());
        //     result += fewest;
        // }
        // return result;
        return 0; //TODO
    }

    @Override
    public long solvePart2() {
        long result = 0;
        for (var machine : machines) {
            long fewest = Machine.fewestPresses(machine.buttons(), machine.joltages());
            result += fewest;
        }
        return result;
    }

    // lights is a "bit set" from left to right, same with buttons
    // this allows us to xor a button with the lights to get the result easily
    // 0x8000 is a 16-bit integer with the top bit set
    public record Machine(char lights, char[] buttons, short[] joltages) {
        public static char lightsFrom(String s) {
            int i = s.length() - 1;
            char lights = 0;
            while (i-- > 1) {
                lights >>>= 1;
                if (s.charAt(i) == '#')
                    lights |= 0x8000;
            }
            return lights;
        }

        public static char buttonsFrom(String s) {
            String[] split = s.substring(1, s.length() - 1).split(",");
            char buttons = 0;
            for (String string : split)
                buttons |= (char)(0x8000 >>> Integer.parseUnsignedInt(string));
            return buttons;
        }

        public static short[] joltagesFrom(String s) {
            String[] split = s.substring(1, s.length() - 1).split(",");
            int n = split.length;
            short[] i = new short[n];
            while (n-- > 0)
                i[n] = (short)Integer.parseInt(split[n]);
            return i;
        }

        public static Machine fromString(String s) {
            String[] split = s.split(" ");
            int n = split.length - 2;
            char[] buttons = new char[n];
            while (n-- > 0)
                buttons[n] = buttonsFrom(split[n + 1]);
            return new Machine(lightsFrom(split[0]), buttons, joltagesFrom(split[split.length - 1]));
        }

        public static long fewestPresses(char lights, char[] buttons) {
            long depth = 0;
            while (true) {
                long press = presses(lights, buttons, 0, depth += 3);
                if (press != Long.MIN_VALUE)
                    return depth - press + 1;
            }
        }

        private static long presses(char lights, char[] buttons, int start, long depth) {
            // probably fast enough not to need memoization
            long largest = Long.MIN_VALUE;
            for (int i = start, len = buttons.length; i < len; i++) {
                char button = buttons[i];
                if (lights == button)
                    return depth;
                if (depth > 1 && i + 1 < len) {
                    long press = presses((char)(lights ^ button), buttons, i + 1, depth - 1);
                    if (press > largest)
                        largest = press;
                }
            }
            return largest;
        }

        public static long fewestPresses(char[] buttons, short[] joltages) {
            return 0L;
        }

        private static short[] pressesJoltages(char lights, char[] buttons, int start, short[] joltages) {
            for (int i = start, len = buttons.length; i < len;) {
                char button = buttons[i++];
                if (i == len)
                    return null;
                short[] newJoltages = incrementJoltages(button, joltages);
                if (lights == button)
                    return newJoltages;
                newJoltages = pressesJoltages((char)(lights ^ button), buttons, i + 1, newJoltages);
                if (newJoltages != null)
                    return newJoltages;
            }
            return null;
        }

        private static char targetLightsFrom(short[] joltages) {
            char lights = 0;
            for (int i = 0, len = joltages.length; i < len; i++)
                if (joltages[i] % 2 == 1)
                    lights |= (char)(0x8000 >>> i);
            return lights;
        }

        private static short[] incrementJoltages(char button, short[] joltages) {
            joltages = joltages.clone();
            int i = 0;
            do {
                if ((button & 0x8000) != 0) // highest bit is set
                    joltages[i]++;
                i++;
            } while ((button <<= 1) != 0);
            return joltages;
        }
    }
}
