public class Main {
    public static void main(String[] args) {
        Point p = new Point(1, 2);
        ColoredPoint cp = new ColoredPoint(1, 2, "RED");
        System.out.println("Нарушение симметричности (instanceof):");
        System.out.println("p.equals(cp) = " + p.equals(cp));
        System.out.println("cp.equals(p) = " + cp.equals(p));

        StrictPoint sp = new StrictPoint(1, 2);
        StrictColoredPoint scp = new StrictColoredPoint(1, 2, "RED");
        System.out.println("\nИсправление 1 (strict class equality):");
        System.out.println("sp.equals(scp) = " + sp.equals(scp));
        System.out.println("scp.equals(sp) = " + scp.equals(sp));

        ComposedColoredPoint ccp1 = new ComposedColoredPoint(1, 2, "RED");
        ComposedColoredPoint ccp2 = new ComposedColoredPoint(1, 2, "RED");
        System.out.println("\nИсправление 2 (композиция):");
        System.out.println("ccp1.equals(ccp2) = " + ccp1.equals(ccp2));
        System.out.println("ccp1.asPoint().equals(p) = " + ccp1.asPoint().equals(p));

        System.out.println("\nЗащита final value class:");
        System.out.println("Наследование объектов-значений математически ломает транзитивность или симметричность.");
        System.out.println("Класс final или record запрещает наследование, предотвращая конфликт полиморфного равенства.");
    }
}
