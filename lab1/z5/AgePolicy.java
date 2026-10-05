public class AgePolicy implements CoursePolicy {
    private final int minAge;

    public AgePolicy(int minAge) {
        this.minAge = minAge;
    }

    @Override
    public boolean check(Course course) {
        return course.getHours() >= minAge;
    }
}