public class Main {
    public static void main(String[] args) {
        String[] lines = {"Java,40", "Python,abc", "SQL,30"};

        for (int i = 0; i < lines.length; i++) {
            int recordNumber = i + 1;
            try {
                int hours = CourseImporter.importLine(recordNumber, lines[i]);
                System.out.println("запись " + recordNumber + ": " + hours + " часов");
            } catch (CourseImportException e) {
                System.out.println("ошибка импорта: " + e.getMessage());
                System.out.println("номер записи: " + e.getRecordNumber());
                System.out.println("причина: " + e.getCause());
            }
        }
    }
}
