package aoc;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CharMatrix2D extends Matrix2D<Character> {

    public CharMatrix2D(int width, int height) {
        super(Character.class, width, height);
    }

    public CharMatrix2D(List<String> lines) {
        super(Character.class, lines.getFirst().length(), lines.size());
        locations().forEach(l -> {
            put(lines.get(l.r()).charAt(l.c()), l);
        });
    }

    static char[] getCharArray(int size) {
        char[] array = new char[size];
        Arrays.fill(array, '\0');
        return array;
    }

    public boolean isValidLocation(Location loc) {
        if (loc == null) {
            return false;
        }
        return (loc.r() >= 0 && loc.r() < height && loc.c() >= 0 && loc.c() < width);
    }

    public Character charAt(Location loc) {
        return charAt(loc.r(), loc.c());
    }

    public Character charAt(int r, int c) {
        if (r >= 0 && r < height && c >= 0 && c < width) {
            return get(r, c);
        } else {
            return '\0';
        }
    }

    public Character getNeighbor(Location loc, Direction dir) {
        return charAt(getNeighborLocation(loc, dir));
    }

    public Location getNeighborLocation(Location loc, Direction dir) {
        return new Location(loc.r() + dir.getDy(), loc.c() + dir.getDx());
    }

    public List<char[]> getWithinRadius(Location centerLoc, int radius) {
        int r = centerLoc.r();
        int c = centerLoc.c();
        Map<Direction, char[]> charsMap = new HashMap<>();
        for (Direction dir : Direction.values()) {
            charsMap.put(dir, getCharArray(radius));
        }

        for (int i = 1; i <= radius; i++) {
            for (Direction dir : Direction.values()) {
                Location l = new Location(r + (i * dir.getDy()), c + (i * dir.getDx()));
                if (isValidLocation(l)) {
                    charsMap.get(dir)[i-1] = charAt(l);
                }
            }
        }

        return charsMap.values().stream().toList();
    }

}
