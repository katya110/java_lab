public class PriceCalculator {
    public static int calculatePrice(Course course, int months) {
        if (course == null) {
            throw new NullPointerException("курс не может быть null");
        }
        if (months <= 0) {
            throw new IllegalArgumentException("месяцев должно быть > 0");
        }
        return course.getPrice() * months;
    }
}
