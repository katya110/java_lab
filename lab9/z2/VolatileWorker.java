public class VolatileWorker implements Runnable {
    private volatile boolean running = true;
    private long iterations = 0;

    @Override
    public void run() {
        while (running) {
            iterations++;
        }
    }

    public void stop() {
        running = false;
    }

    public long getIterations() {
        return iterations;
    }
}
