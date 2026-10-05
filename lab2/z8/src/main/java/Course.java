public class Course {
    private final String title;
    private final int requiredHours;
    private int completedHours;

    public Course(String title, int requiredHours) {
        this.title = title;
        this.requiredHours = requiredHours;
        this.completedHours = 0;
    }

    public String getTitle() { return title; }
    public int getRequiredHours() { return requiredHours; }
    public int getCompletedHours() { return completedHours; }

    public void completeHours(int hours) {
        if (hours < 0) {
            throw new IllegalArgumentException("часы не могут быть отрицательными");
        }
        this.completedHours += hours;
    }

    public boolean isFinished() {
        return completedHours >= requiredHours;
    }
}
