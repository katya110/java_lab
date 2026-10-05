public class Worker implements First, Second {
    @Override
    public String greet() {
        return First.super.greet() + " и " + Second.super.greet();
    }
}