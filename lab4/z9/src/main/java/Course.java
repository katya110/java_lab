public class Course {
    private int durationHours;

    public void setDuration(int hours) {
        if (hours < 1 || hours > 100) {
            throw new IllegalArgumentException("Продолжительность должна быть от 1 до 100 часов");
        }
        this.durationHours = hours;
    }

    public int getDurationHours() {
        return durationHours;
    }
}
