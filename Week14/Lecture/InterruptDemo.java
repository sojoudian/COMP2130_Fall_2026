public class InterruptDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(60000);
                System.out.println("Finished");
            } catch (InterruptedException e) {
                System.out.println("Stopped: " + e.getMessage());
            }
        });
        worker.start();
        Thread.sleep(100);
        worker.interrupt();
        worker.join();
    }
}
