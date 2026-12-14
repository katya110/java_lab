public class OnlineCourse extends Course {
    public OnlineCourse(String name) {
        super(name);
    }

    @Override
    public String toString() {
        return "ОнлайнКурс[" + getName() + "]";
    }
}
