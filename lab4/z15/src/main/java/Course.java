public class Course {
    private final String id;
    private final boolean isOpen;
    private int seats;

    public Course(String id, boolean isOpen, int seats) {
        this.id = id;
        this.isOpen = isOpen;
        this.seats = seats;
    }

    public void reserveSeat() {
        if (!isOpen) {
            throw new BusinessRuleException(ErrorCode.COURSE_CLOSED, "Курс закрыт для записи");
        }
        if (seats <= 0) {
            throw new BusinessRuleException(ErrorCode.COURSE_FULL, "Нет свободных мест");
        }
        seats--;
    }
}
