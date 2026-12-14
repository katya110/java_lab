public class ReportGenerator {
    
    public void generateWithConcat(int iterations) {
        String result = "";
        for (int i = 0; i < iterations; i++) {
            result += "line ";
        }
    }

    public void generateWithBuilder(int iterations) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            builder.append("line ");
        }
        builder.toString();
    }
}
