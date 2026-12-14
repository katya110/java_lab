import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class DateParser {
    private final DateTimeFormatter formatter;
    private final String fieldName;

    public DateParser(String fieldName) {
        this.fieldName = fieldName;
        this.formatter = DateTimeFormatter.ofPattern("dd.MM.uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
    }

    public LocalDate parse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("поле '" + fieldName + "' не может быть null");
        }
        
        try {
            return LocalDate.parse(input, formatter);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                "недопустимое значение для поля '" + fieldName + "': '" + input + "'", e
            );
        }
    }
}
