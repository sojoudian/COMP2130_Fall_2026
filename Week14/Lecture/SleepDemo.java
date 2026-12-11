public class SleepDemo {
    public static void main(String[] args) {
        Runnable nap = () -> {
            try {
                Thread.sleep(500);
                System.out.println("Awake");
            } catch (InterruptedException e) {
                System.out.println("Stopped early");
            }
        };
        new Thread(nap).start();
    }
}
