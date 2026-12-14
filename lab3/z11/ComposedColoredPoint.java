public class ComposedColoredPoint {
    private final Point point;
    private final String color;

    public ComposedColoredPoint(int x, int y, String color) {
        this.point = new Point(x, y);
        this.color = color;
    }

    public Point asPoint() {
        return point;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ComposedColoredPoint)) return false;
        ComposedColoredPoint cp = (ComposedColoredPoint) o;
        return cp.point.equals(point) && cp.color.equals(color);
    }
}
