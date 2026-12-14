import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CourseCodeParser {
    private static final Pattern PATTERN = Pattern.compile("^([A-Z]+)-(\\d+)$");

    public CourseCode parse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("строка равна null");
        }

        Matcher matcher = PATTERN.matcher(input);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("неверный формат: '" + input + "'");
        }

        String prefix = matcher.group(1);
        int number = Integer.parseInt(matcher.group(2));

        return new CourseCode(prefix, number);
    }
}
