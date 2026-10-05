public class SystemClock implements ClockProvider {
    @Override
    public long now() {
        return System.currentTimeMillis();
    }
}