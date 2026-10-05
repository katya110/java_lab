public class Main {
    public static void main(String[] args) {
        System.out.println("1) закрытие при успехе");
        try (Resource r = new Resource("ресурс-1")) {
            r.use();
        } catch (Exception e) {
            System.out.println("поймано: " + e.getMessage());
        }

        System.out.println("\n2) закрытие при исключении в работе");
        try (Resource r = new Resource("ресурс-2")) {
            r.setFailOnUse(true);
            r.use();
        } catch (Exception e) {
            System.out.println("поймано: " + e.getMessage());
        }

        System.out.println("\n3) ошибка и в работе, и в close (suppressed)");
        try (Resource r = new Resource("ресурс-3")) {
            r.setFailOnUse(true);
            r.setFailOnClose(true);
            r.use();
        } catch (Exception e) {
            System.out.println("основное: " + e.getMessage());
            System.out.println("suppressed:");
            for (Throwable s : e.getSuppressed()) {
                System.out.println("  - " + s.getMessage());
            }
        }
    }
}
