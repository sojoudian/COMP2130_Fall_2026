public class JoinDemo {
    static int result = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                return;
            }
            result = 42;
        });
        worker.start();
        worker.join();
        System.out.println(result);
    }
}
