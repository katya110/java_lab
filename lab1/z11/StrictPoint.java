public class StrictPoint {
    private final int x;
    private final int y;

    public StrictPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        StrictPoint other = (StrictPoint) obj;
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {
        return 10 * x + y;
    }
}