public class OrientationTask3_ClockTest {
    public static void main(String[] args) {
        Clock c = Clock.getInstance();
        System.out.println("Initial time: " + c.getTime());
        c.setTime(5.5);
        System.out.println("After setTime(5.5): " + c.getTime());
        c.advance(2.25);
        System.out.println("After advance(2.25): " + c.getTime());
    }
}
