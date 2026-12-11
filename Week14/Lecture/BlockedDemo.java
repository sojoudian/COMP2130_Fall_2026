public class BlockedDemo {
    public static void main(String[] args) throws InterruptedException {
        Object lock = new Object();
        Thread blocked = new Thread(() -> {
            synchronized (lock) { }
        });
        Thread waiting = new Thread(() -> {
            try { blocked.join(); } catch (InterruptedException e) { }
        });
        System.out.println(Thread.currentThread().getState());
        synchronized (lock) {
            blocked.start();
            waiting.start();
            Thread.sleep(200);
            System.out.println(blocked.getState());
            System.out.println(waiting.getState());
        }
    }
}
