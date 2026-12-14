public class StrictColoredPoint extends StrictPoint {
    private final String color;

    public StrictColoredPoint(int x, int y, String color) {
        super(x, y);
        this.color = color;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StrictColoredPoint cp = (StrictColoredPoint) o;
        return super.equals(o) && cp.color.equals(color);
    }
}
