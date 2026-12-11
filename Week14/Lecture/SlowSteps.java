public class SlowSteps {
    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();
        for (int step = 1; step <= 3; step++) {
            Thread.sleep(1000);
            System.out.println("Step " + step + " done");
        }
        long ms = System.currentTimeMillis() - start;
        System.out.println("Seconds: " + ms / 1000);
        System.out.println("Thread: " + Thread.currentThread().getName());
    }
}
