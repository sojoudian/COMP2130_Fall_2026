public class StateDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try { Thread.sleep(500); } catch (InterruptedException e) { }
        });
        System.out.println(worker.getState() + " " + worker.isAlive());
        worker.start();
        Thread.sleep(100);
        System.out.println(worker.getState() + " " + worker.isAlive());
        worker.join();
        System.out.println(worker.getState() + " " + worker.isAlive());
    }
}
