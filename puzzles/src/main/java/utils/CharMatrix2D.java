package utils;

import lombok.Getter;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CharMatrix2D extends Matrix2D<Character> {

    @Getter
    public enum Direction {
        LEFT(-1, 0),
        RIGHT(1, 0),
        UP(0, -1),
        DOWN(0, 1),
        UP_RIGHT(1, -1),
        UP_LEFT(-1, -1),
        DOWN_RIGHT(1, 1),
        DOWN_LEFT(-1, 1);

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        private final int dx;
        private final int dy;
    }

    public static final Set<Direction> L_R_U_D_DIRS = Set.of(
            CharMatrix2D.Direction.LEFT, CharMatrix2D.Direction.RIGHT,
            CharMatrix2D.Direction.UP, CharMatrix2D.Direction.DOWN);

    public static CharMatrix2D from(String text) {
        return Matrix2D.from(text, CharMatrix2D::new, CharMatrix2D::put);
    }

    public CharMatrix2D(int width, int height) {
        super(Character.class, width, height);
    }

    public CharMatrix2D(List<String> lines) {
        super(Character.class, lines.getFirst().length(), lines.size());
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                put(x, y, line.charAt(x));
            }
        }
    }

    public void put(ValueWithCoord<String> valueWithCoord) {
        put(valueWithCoord.coord(), valueWithCoord.value().charAt(0));
    }

    public Character getNeighbor(Coord coord, Direction dir) {
        return get(getNeighborCoord(coord, dir));
    }

    public Coord getNeighborCoord(Coord coord, Direction dir) {
        return new Coord(coord.x() + dir.getDx(), coord.y() + dir.getDy());
    }

    public Map<Direction, Character[]> getWithinRadius(Coord centerCoord, int radius) {
        int x = centerCoord.x();
        int y = centerCoord.y();
        Map<Direction, Character[]> charsMap = new EnumMap<>(Direction.class);
        for (Direction dir : Direction.values()) {
            charsMap.put(dir, buildVector(radius,'\0'));
        }

        for (int i = 1; i <= radius; i++) {
            for (Direction dir : Direction.values()) {
                Coord coord = new Coord(x + (i * dir.getDx()), y + (i * dir.getDy()));
                if (isValid(coord)) {
                    charsMap.get(dir)[i-1] = get(coord);
                }
            }
        }

        return charsMap;
    }

    public Coord findStartingFromCoord(Coord fromCoord, Direction dir, char value) {
        Coord nextCoord = getNeighborCoord(fromCoord, dir);
        while (isValid(nextCoord)) {
            if (get(nextCoord) == value) {
                return nextCoord;
            }
            nextCoord = getNeighborCoord(nextCoord, dir);
        }
        return null;
    }
}
