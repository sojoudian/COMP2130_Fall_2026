public class StopFails {
    public static void main(String[] args) {
        Thread worker = new Thread(() -> System.out.println("Working"));
        worker.stop();
    }
}
