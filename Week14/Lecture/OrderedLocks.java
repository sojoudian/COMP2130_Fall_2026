public class OrderedLocks {
    static void pause() {
        try { Thread.sleep(100); } catch (InterruptedException e) { }
    }
    public static void main(String[] args) {
        Object a = new Object();
        Object b = new Object();
        new Thread(() -> {
            synchronized (a) {
                pause();
                synchronized (b) { System.out.println("first"); }
            }
        }).start();
        new Thread(() -> {
            synchronized (a) {
                pause();
                synchronized (b) { System.out.println("second"); }
            }
        }).start();
    }
}
