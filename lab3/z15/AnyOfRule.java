import java.util.List;

public class AnyOfRule implements Rule {
    private final List<Rule> rules;
    
    public AnyOfRule(List<Rule> rules) { this.rules = rules; }
    
    @Override
    public RuleResult evaluate(Student student, Course course) {
        StringBuilder reasons = new StringBuilder();
        for (Rule rule : rules) {
            RuleResult result = rule.evaluate(student, course);
            if (result instanceof Approved) return result;
            reasons.append(((Denied) result).reason()).append("; ");
        }
        return new Denied("Ни одно альтернативное условие не выполнено: [" + reasons + "]");
    }
}
