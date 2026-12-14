public class SystemClock implements ClockProvider {
    @Override
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
