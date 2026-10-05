public class PointWithColor {
    private final Point point;
    private final String color;

    public PointWithColor(int x, int y, String color) {
        this.point = new Point(x, y);
        this.color = color;
    }

    public Point getPoint() { return point; }
    public String getColor() { return color; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PointWithColor)) return false;
        PointWithColor other = (PointWithColor) obj;
        return point.equals(other.point) && color.equals(other.color);
    }

    @Override
    public int hashCode() {
        return 10 * point.hashCode() + color.hashCode();
    }
}