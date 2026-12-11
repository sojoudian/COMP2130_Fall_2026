public class NoJoin {
    static int result = 0;

    public static void main(String[] args) {
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                return;
            }
            result = 42;
        });
        worker.start();
        System.out.println(result);
    }
}
