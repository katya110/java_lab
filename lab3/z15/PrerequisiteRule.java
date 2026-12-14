public class PrerequisiteRule implements Rule {
    @Override
    public RuleResult evaluate(Student student, Course course) {
        if (course.prereq() == null || course.prereq().isEmpty()) return new Approved();
        return student.courses().contains(course.prereq())
            ? new Approved()
            : new Denied("Отсутствует пререквизит: " + course.prereq());
    }
}
