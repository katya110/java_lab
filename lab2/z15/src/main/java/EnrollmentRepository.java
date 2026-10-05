public class EnrollmentRepository {
    private boolean failNext = false;
    private boolean rejectNext = false;

    public void setFailNext(boolean fail) {
        this.failNext = fail;
    }

    public void setRejectNext(boolean reject) {
        this.rejectNext = reject;
    }

    public void save(String studentId, String courseId) throws InfrastructureException, EnrollmentRejectedException {
        if (failNext) {
            throw new InfrastructureException("DB down", new RuntimeException("Connection refused"));
        }
        if (rejectNext) {
            throw new EnrollmentRejectedException("Course full", new RuntimeException("Capacity 0"));
        }
    }
}
