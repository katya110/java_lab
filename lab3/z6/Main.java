public class Main {
    public static void main(String[] args) {
        TaskProcessor wrongRef = new WrongProcessor();
        Object myData = "Текстовые данные";
        
        wrongRef.processData(myData);
        
        TaskProcessor correctRef = new CorrectProcessor();
        correctRef.processData(myData);
    }
}
