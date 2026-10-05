public class Main {
    public static void main(String[] args) {
        System.out.println("1) нарушение симметричности");
        Point p = new Point(1, 2);
        ColoredPoint cp = new ColoredPoint(1, 2, "red");
        System.out.println("p.equals(cp): " + p.equals(cp));
        System.out.println("cp.equals(p): " + cp.equals(p));

        System.out.println("\n2) исправление strict class equality");
        StrictPoint sp1 = new StrictPoint(1, 2);
        StrictPoint sp2 = new StrictPoint(1, 2);
        StrictColoredPoint scp1 = new StrictColoredPoint(1, 2, "red");
        StrictColoredPoint scp2 = new StrictColoredPoint(1, 2, "red");
        System.out.println("sp1.equals(sp2): " + sp1.equals(sp2));
        System.out.println("scp1.equals(scp2): " + scp1.equals(scp2));
        System.out.println("sp1.equals(scp1): " + sp1.equals(scp1));

        System.out.println("\n3) исправление композицией");
        PointWithColor pwc1 = new PointWithColor(1, 2, "red");
        PointWithColor pwc2 = new PointWithColor(1, 2, "red");
        System.out.println("pwc1.equals(pwc2): " + pwc1.equals(pwc2));
        System.out.println("p.equals(pwc1): " + p.equals(pwc1));
    }
}