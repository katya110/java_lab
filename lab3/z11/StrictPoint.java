public class StrictPoint {
    private final int x;
    private final int y;

    public StrictPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StrictPoint p = (StrictPoint) o;
        return p.x == x && p.y == y;
    }
}
