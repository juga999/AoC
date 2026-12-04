package aoc.y2026.day3;

import aoc.Day;
import utils.CharMatrix2D;
import utils.Matrix2D;

import java.util.List;

public class Day3 extends Day {

    public boolean areTrees(CharMatrix2D forest, Matrix2D.Coord... coords) {
        if (!forest.areValid(coords)) {
            return false;
        }
        for (Matrix2D.Coord c : coords) {
            if (forest.get(c) != '#') {
                return false;
            }
        }
        return true;
    }

    public boolean hasSquare(CharMatrix2D forest, Matrix2D.Coord tree, int dx, int dy) {
        Matrix2D.Coord coord1 = new Matrix2D.Coord(tree.x() + dx, tree.y() + dy);
        Matrix2D.Coord coord2 = new Matrix2D.Coord(coord1.x() - dy, coord1.y() + dx);
        Matrix2D.Coord coord3 = new Matrix2D.Coord(coord2.x() - dx, coord2.y() - dy);

        return areTrees(forest, coord1, coord2, coord3);
    }

    public boolean hasSquare(CharMatrix2D forest, Matrix2D.Coord tree, int dim) {
        return hasSquare(forest, tree, dim, 0);
    }

    public int rotatedSquareCount(CharMatrix2D forest, Matrix2D.Coord tree, int dim) {
        int count = 0;
        int dx = dim;
        int dy = 0;
        while (dx > 0) {
            if (hasSquare(forest, tree, dx, dy)) {
                ++count;
            }
            --dx;
            ++dy;
        }
        return count;
    }

    public int run1(String dataPath) {
        int count = 0;
        CharMatrix2D forest = new CharMatrix2D(Day.getInputDataLines("2026", getClass(), dataPath));
        List<Matrix2D.Coord> trees = forest.locate('#');
        for (Matrix2D.Coord tree : trees) {
            for (int k = 1; k < forest.getWidth() - tree.x(); k++) {
                if (hasSquare(forest, tree, k)) {
                    ++count;
                }
            }
        }
        return count;
    }

    public int run2(String dataPath) {
        int count = 0;
        CharMatrix2D forest = new CharMatrix2D(Day.getInputDataLines("2026", getClass(), dataPath));
        List<Matrix2D.Coord> trees = forest.locate('#');
        for (Matrix2D.Coord tree : trees) {
            for (int k = 1; k < forest.getWidth(); k++) {
                count += rotatedSquareCount(forest, tree, k);
            }

        }
        return count;
    }
}
