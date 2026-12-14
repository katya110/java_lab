import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {
            enrollStudent("123-456-789", "CS-101");
        } catch (EnrollmentRejectedException e) {
            System.out.println("Вызов getMessage(): " + e.getMessage());
            System.out.println("Вызов toString(): " + e.toString());
            System.out.println("Доступ к полям (Student ID): " + e.getStudentId());
            System.out.println("Исходная причина (Cause): " + e.getCause().getMessage());
        }
    }

    static void enrollStudent(String studentId, String courseId) {
        try {
            connectToDatabase();
        } catch (SQLException e) {
            throw new EnrollmentRejectedException(studentId, courseId, "ERR_DB_TIMEOUT", e);
        }
    }

    static void connectToDatabase() throws SQLException {
        throw new SQLException("Access denied for user 'admin' (using password: password123!)");
    }
}
