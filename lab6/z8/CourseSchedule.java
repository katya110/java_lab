import java.time.LocalDate;

public class CourseSchedule {

    public LocalDate calculateNextModuleStart(LocalDate currentStart, int monthsToAdd) {
        return currentStart.plusMonths(monthsToAdd);
    }

    public LocalDate calculateLastStudyDay(LocalDate moduleStart, int durationWeeks) {
        return moduleStart.plusWeeks(durationWeeks).minusDays(1);
    }

    public boolean isLeapYear(LocalDate date) {
        return date.isLeapYear();
    }
}
