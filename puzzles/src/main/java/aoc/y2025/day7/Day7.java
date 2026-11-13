package aoc.y2025.day7;

import aoc.Day;
import utils.CharMatrix2D;
import utils.Matrix2D;

import java.util.List;

public class Day7 extends Day {

    public long run2(String dataPath) {
        List<String> data = Day.getInputDataLines("2025", getClass(), dataPath);

        CharMatrix2D matrix = new CharMatrix2D(data);

        Matrix2D<Long> visitMatrix = new Matrix2D<Long>(Long.class, matrix.getWidth(), matrix.getHeight());
        visitMatrix.fill(0L);

        matrix.forEachValueWithCoord((entry -> {
            if (entry.value() == 'S') {
                visitMatrix.put(entry.coord(), 1L);
                Matrix2D.Coord bottomNode  = matrix.getNeighborCoord(entry.coord(), CharMatrix2D.Direction.DOWN);
                visitMatrix.put(bottomNode, 1L);
            } else if ((entry.value() == '.') && (visitMatrix.get(entry.coord()) > 0)) {
                Matrix2D.Coord bottomNode = matrix.getNeighborCoord(entry.coord(), CharMatrix2D.Direction.DOWN);
                if (matrix.isValid(bottomNode) && matrix.get(bottomNode) == '^') {
                    Matrix2D.Coord bottomLeftNode = matrix.getNeighborCoord(entry.coord(), CharMatrix2D.Direction.DOWN_LEFT);
                    if (matrix.isValid(bottomLeftNode)) {
                        visitMatrix.update(bottomLeftNode, v -> v + visitMatrix.get(entry.coord()));
                    }
                    Matrix2D.Coord bottomRightNode = matrix.getNeighborCoord(entry.coord(), CharMatrix2D.Direction.DOWN_RIGHT);
                    if (matrix.isValid(bottomRightNode)) {
                        visitMatrix.update(bottomRightNode, v -> v + visitMatrix.get(entry.coord()));
                    }
                } else if (matrix.isValid(bottomNode)) {
                    visitMatrix.update(bottomNode, v -> v + visitMatrix.get(entry.coord()));
                }
            }
        }));
        long count = 0;
        for (int x = 0; x < visitMatrix.getWidth(); x++) {
            count += visitMatrix.get(x, visitMatrix.getHeight() - 1);
        }
        return count;
    }

}
