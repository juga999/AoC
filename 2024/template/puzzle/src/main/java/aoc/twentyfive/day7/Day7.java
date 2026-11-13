package aoc.twentyfive.day7;

import aoc.CharMatrix2D;
import aoc.Day;
import aoc.Matrix2D;

import java.util.List;

public class Day7 {

    public long run1(String dataPath) {
        long[] count = {0L};
        List<String> data = Day.getInputDataLines("2025", getClass(), dataPath);
        CharMatrix2D matrix = new CharMatrix2D(data);
        matrix.locations().forEach((l) -> {
            Character c = matrix.charAt(l);
            Character up = matrix.getNeighbor(l, Matrix2D.Direction.UP);
            if ((up == 'S' || up == '|') && c != '^') {
                matrix.put('|', l);
            } else if (c == '^' && up == '|') {
                ++count[0];
                matrix.put('|', matrix.getNeighborLocation(l, Matrix2D.Direction.LEFT));
                matrix.put('|', matrix.getNeighborLocation(l, Matrix2D.Direction.RIGHT));
            }
        });
        return count[0];
    }

    public long run2(String dataPath) {
        List<String> data = Day.getInputDataLines("2025", getClass(), dataPath);
        CharMatrix2D matrix = new CharMatrix2D(data);
        Matrix2D.Location start = matrix.findFirst('S');
        return goDown(matrix, matrix.getNeighborLocation(start, Matrix2D.Direction.DOWN)) + 1;
    }

    public long goDown(CharMatrix2D matrix, Matrix2D.Location l) {
        long count = 0;
        Matrix2D.Location down = matrix.getNeighborLocation(l, Matrix2D.Direction.DOWN);
        Character downChar = matrix.charAt(down);
        if (downChar == '\0') {
            System.out.println(l);
            return count;
        } else if (downChar == '^') {
            count += 1;
            count += goDown(matrix, matrix.getNeighborLocation(down, Matrix2D.Direction.LEFT));
            count += goDown(matrix, matrix.getNeighborLocation(down, Matrix2D.Direction.RIGHT));
        } else {
            count += goDown(matrix, down);
        }
        return count;
    }
}
