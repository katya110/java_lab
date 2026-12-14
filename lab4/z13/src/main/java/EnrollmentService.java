public class EnrollmentService {
    public enum Status { OPEN, CLOSED }
    public enum Result { APPROVED, REJECTED }

    public Result enroll(Status status, boolean hasSeats, boolean hasPrerequisite, boolean alreadyEnrolled) {
        if (status == Status.CLOSED) return Result.REJECTED;
        if (alreadyEnrolled) return Result.REJECTED;
        if (!hasSeats) return Result.REJECTED;
        if (!hasPrerequisite) return Result.REJECTED;
        
        return Result.APPROVED;
    }
}
