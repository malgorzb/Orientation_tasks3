public class Clock {
    private static final Clock INSTANCE = new Clock();
    private double time = 0.0;

    private Clock() {}

    public static Clock getInstance() {
        return INSTANCE;
    }

    public synchronized double getTime() {
        return time;
    }

    public synchronized void setTime(double newTime) {
        if (newTime < time) {
            // usually not allowed in a forward-moving simulation, but we allow it if caller wants.
            // Optionally throw an exception. Here we allow setting backwards for flexibility.
        }
        time = newTime;
    }

    public synchronized void advance(double delta) {
        if (delta < 0) throw new IllegalArgumentException("delta must be non-negative");
        time += delta;
    }
}
