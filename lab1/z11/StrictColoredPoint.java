public class StrictColoredPoint extends StrictPoint {
    private final String color;

    public StrictColoredPoint(int x, int y, String color) {
        super(x, y);
        this.color = color;
    }

    public String getColor() { return color; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        StrictColoredPoint other = (StrictColoredPoint) obj;
        return color.equals(other.color);
    }

    @Override
    public int hashCode() {
        return 10 * super.hashCode() + color.hashCode();
    }
}