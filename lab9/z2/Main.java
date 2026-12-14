public class Main {
    public static void main(String[] args) throws InterruptedException {
        BrokenWorker broken = new BrokenWorker();
        Thread brokenThread = new Thread(broken);
        brokenThread.setDaemon(true);
        brokenThread.start();

        Thread.sleep(100);
        broken.stop();
        brokenThread.join(300);
        boolean brokenAlive = brokenThread.isAlive();

        System.out.println("некорректный worker (без volatile):");
        System.out.println("  - жив после stop() и join(300мс): " + brokenAlive);
        System.out.println("  - выполнено итераций: " + broken.getIterations());

        VolatileWorker safe = new VolatileWorker();
        Thread safeThread = new Thread(safe);
        safeThread.setDaemon(true);
        safeThread.start();

        Thread.sleep(100);
        safe.stop();
        safeThread.join(300);

        System.out.println("\nисправленный worker (с volatile):");
        System.out.println("  - жив после stop() и join(300мс): " + safeThread.isAlive());
        System.out.println("  - выполнено итераций: " + safe.getIterations());
    }
}
