public class Course {
    private int completedHours = 0;

    public void completeHours(int hours) {
        if (hours < 0) {
            throw new IllegalArgumentException("Часы не могут быть отрицательными");
        }
        this.completedHours += hours;
    }

    public int getCompletedHours() {
        return completedHours;
    }
}
