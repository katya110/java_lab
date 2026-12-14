public class TopicCourseLink {
    private final String topic;
    private final String courseName;

    public TopicCourseLink(String topic, String courseName) {
        this.topic = topic;
        this.courseName = courseName;
    }

    public String getTopic() {
        return topic;
    }

    public String getCourseName() {
        return courseName;
    }
}
