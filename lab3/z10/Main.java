public class Main {
    public static void main(String[] args) {
        System.out.println("Создаем объект Document, который реализует Printable и Displayable.");
        System.out.println("Оба интерфейса имеют default-метод showInfo() с одинаковой сигнатурой.\n");
        
        Document doc = new Document();
        doc.showInfo();
    }
}
