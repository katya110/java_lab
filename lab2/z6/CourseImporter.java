public class CourseImporter {
    public static int importLine(int recordNumber, String line) throws CourseImportException {
        try {
            return Parser.parseHours(line);
        } catch (NumberFormatException e) {
            throw new CourseImportException(
                recordNumber,
                "неверный формат часов",
                e
            );
        }
    }
}
