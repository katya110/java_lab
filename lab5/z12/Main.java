public class Main {
    public static void main(String[] args) {
        Repository<User, Integer> userRepository = new InMemoryRepository<>();

        userRepository.save(new User(1, "Alice"));
        userRepository.save(new User(2, "Bob"));
        userRepository.save(new User(3, "Charlie"));

        System.out.println("Все сущности: " + userRepository.findAll());
        
        System.out.println("Поиск ID 2: " + userRepository.findById(2));
        System.out.println("Поиск ID 99: " + userRepository.findById(99));

        userRepository.deleteById(2);
        
        System.out.println("После удаления ID 2: " + userRepository.findAll());
    }
}
