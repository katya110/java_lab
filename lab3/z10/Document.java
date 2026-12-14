public class Document implements Printable, Displayable {
    @Override
    public void showInfo() {
        System.out.println("Разрешение конфликта: множественное наследование default-методов.");
        
        System.out.println("Выбор 1: Вызываем метод из интерфейса Printable:");
        Printable.super.showInfo();
        
        System.out.println("Выбор 2: Вызываем метод из интерфейса Displayable:");
        Displayable.super.showInfo();
        
        System.out.println("Выбор 3: Добавляем собственное специфичное поведение класса Document.");
    }
}
