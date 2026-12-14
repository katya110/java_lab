public class AgeRule implements Rule {
    private final int minAge;
    
    public AgeRule(int minAge) { this.minAge = minAge; }
    
    @Override
    public RuleResult evaluate(Student student, Course course) {
        return student.age() >= minAge 
            ? new Approved() 
            : new Denied("Не проходит по возрасту: " + student.age() + " < " + minAge);
    }
}
