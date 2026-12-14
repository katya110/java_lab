public class Course {
    private final String name;
    private final String level;
    private final int duration;

    public Course(String name, String level, int duration) {
        this.name = name;
        this.level = level;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public String getLevel() {
        return level;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return name + " (" + level + ", " + duration + "ч)";
    }
}
