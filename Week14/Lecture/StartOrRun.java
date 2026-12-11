public class StartOrRun {
    public static void main(String[] args) {
        Runnable task = () -> System.out.println(Thread.currentThread().getName());
        Thread worker = new Thread(task, "worker");
        worker.run();
        worker.start();
    }
}
