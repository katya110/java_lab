import java.util.List;

public class AllOfRule implements Rule {
    private final List<Rule> rules;
    
    public AllOfRule(List<Rule> rules) { this.rules = rules; }
    
    @Override
    public RuleResult evaluate(Student student, Course course) {
        for (Rule rule : rules) {
            RuleResult result = rule.evaluate(student, course);
            if (result instanceof Denied) return result; // fail-fast
        }
        return new Approved();
    }
}
