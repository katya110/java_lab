public class CourseParser {
    public static ParseResult parseCourse(String line) {
        String[] parts = line.split(",");
        if (parts.length != 3) {
            return ParseResult.fail("ожидается 3 поля");
        }
        try {
            int price = Integer.parseInt(parts[2]);
            return ParseResult.ok(new Course(parts[0], parts[1], price));
        } catch (NumberFormatException e) {
            return ParseResult.fail("неверный формат цены");
        }
    }
}
