public class CapacityRule implements Rule {
    @Override
    public RuleResult evaluate(Student student, Course course) {
        return course.currentEnrolled() < course.capacity()
            ? new Approved()
            : new Denied("Нет свободных мест");
    }
}
