public class ColoredPoint extends Point {
    private final String color;

    public ColoredPoint(int x, int y, String color) {
        super(x, y);
        this.color = color;
    }

    public String getColor() { return color; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ColoredPoint)) return false;
        if (!super.equals(obj)) return false;
        ColoredPoint other = (ColoredPoint) obj;
        return color.equals(other.color);
    }

    @Override
    public int hashCode() {
        return 10 * super.hashCode() + color.hashCode();
    }
}