import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        CourseSchedule schedule = new CourseSchedule();

        LocalDate firstModule = LocalDate.of(2024, 9, 1);
        
        LocalDate secondModule = schedule.calculateNextModuleStart(firstModule, 2);
        
        LocalDate lastDay = schedule.calculateLastStudyDay(secondModule, 4);

        System.out.println("дата старта первого модуля: " + firstModule);
        System.out.println("дата старта второго модуля: " + secondModule);
        System.out.println("исходная дата первого модуля после вычислений: " + firstModule);
        
        System.out.println();
        System.out.println("последний учебный день второго модуля (через 4 недели): " + lastDay);
        
        System.out.println();
        System.out.println("является ли " + firstModule.getYear() + " год високосным: " + schedule.isLeapYear(firstModule));
        
        LocalDate nextYear = LocalDate.of(2025, 9, 1);
        System.out.println("является ли " + nextYear.getYear() + " год високосным: " + schedule.isLeapYear(nextYear));
    }
}
