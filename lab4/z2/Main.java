import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class Main {
    private static boolean isServerRunning = false;

    public static void main(String[] args) {
        try {
            setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("1. Неверный аргумент: " + e.getClass().getSimpleName() + " (Unchecked)");
        }

        try {
            readConfigFile();
        } catch (FileNotFoundException e) {
            System.out.println("2. Отсутствующий файл: " + e.getClass().getSimpleName() + " (Checked)");
        }

        try {
            startServer();
            startServer(); 
        } catch (IllegalStateException e) {
            System.out.println("3. Нарушение состояния: " + e.getClass().getSimpleName() + " (Unchecked)");
        }

        try {
            connectToNetwork();
        } catch (IOException e) {
            System.out.println("4. Сетевой отказ: " + e.getClass().getSimpleName() + " (Checked)");
        }

        try {
            loadProperties();
        } catch (RuntimeException e) {
            System.out.println("5. Ошибка конфигурации: " + e.getClass().getSimpleName() + " (Unchecked)");
        }

        try {
            queryDatabase();
        } catch (SQLException e) {
            System.out.println("6. Ошибка БД: " + e.getClass().getSimpleName() + " (Checked)");
        }

        try {
            String text = null;
            text.length();
        } catch (NullPointerException e) {
            System.out.println("7. Обращение к null: " + e.getClass().getSimpleName() + " (Unchecked)");
        }

        try {
            int[] arr = new int[0];
            int item = arr[1];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("8. Выход за границы: " + e.getClass().getSimpleName() + " (Unchecked)");
        }

        System.out.println("9. Недостаток памяти: OutOfMemoryError (Error - Невозможность восстановления)");
        System.out.println("10. Бесконечная рекурсия: StackOverflowError (Error - Невозможность восстановления)");
    }

    static void setAge(int age) {
        if (age < 0) throw new IllegalArgumentException("Возраст не может быть отрицательным");
    }

    static void readConfigFile() throws FileNotFoundException {
        throw new FileNotFoundException("Файл config.xml не найден");
    }

    static void startServer() {
        if (isServerRunning) throw new IllegalStateException("Сервер уже запущен");
        isServerRunning = true;
    }

    static void connectToNetwork() throws IOException {
        throw new IOException("Таймаут соединения с 192.168.0.1");
    }

    static void loadProperties() {
        throw new RuntimeException("Отсутствует обязательный ключ API_KEY");
    }
    
    static void queryDatabase() throws SQLException {
        throw new SQLException("Подключение к БД разорвано");
    }
}
