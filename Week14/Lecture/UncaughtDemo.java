public class UncaughtDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            throw new RuntimeException("failed");
        }, "worker");
        worker.start();
        worker.join();
        System.out.println("main goes on");
    }
}
