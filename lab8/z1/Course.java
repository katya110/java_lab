public class Course {
    private final String code;
    private final Level level;
    private final int duration;

    public Course(String code, Level level, int duration) {
        this.code = code;
        this.level = level;
        this.duration = duration;
    }

    public String getCode() {
        return code;
    }

    public Level getLevel() {
        return level;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "уровень: " + level.name().toLowerCase() + " | часы: " + duration + " | код: " + code;
    }
}
