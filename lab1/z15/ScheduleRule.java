public class ScheduleRule implements EnrollmentRule {
    private final String preferredSchedule;

    public ScheduleRule(String preferredSchedule) {
        this.preferredSchedule = preferredSchedule;
    }

    @Override
    public EnrollmentResult check(Student student, Course course) {
        if (course.getSchedule().equals(preferredSchedule)) {
            return new Accepted("расписание подходит");
        }
        return new Partial("расписание не совпадает с предпочтениями");
    }
}