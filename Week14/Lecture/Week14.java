public class Week14 {
    static final Object NETWORK = new Object();
    static final Object DISK = new Object();

    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();
        Stats stats = new Stats();
        Thread a = new Thread(new DownloadTask("a.zip", stats), "first");
        Thread b = new Thread(new DownloadTask("b.zip", stats), "second");
        Thread c = new Thread(new DownloadTask("c.zip", stats), "third");
        System.out.println(a.getState() + " " + a.isAlive());
        a.start();
        b.start();
        c.start();
        a.join();
        b.join();
        c.join();
        System.out.println(a.getState() + " " + a.isAlive());
        long ms = System.currentTimeMillis() - start;
        System.out.println("Seconds: " + ms / 1000);
        System.out.println("Bytes: " + stats.getBytes());
        System.out.println("All done");
    }
}

class Stats {
    private int bytes = 0;

    public synchronized void add() {
        bytes = bytes + 1;
    }

    public int getBytes() {
        return bytes;
    }
}

class DownloadTask implements Runnable {
    private String file;
    private Stats stats;

    DownloadTask(String file, Stats stats) {
        this.file = file;
        this.stats = stats;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            Thread.sleep(1000);
            for (int i = 0; i < 100000; i++) {
                stats.add();
            }
            synchronized (Week14.NETWORK) {
                synchronized (Week14.DISK) {
                    System.out.println(name + ": " + file + " done");
                }
            }
        } catch (InterruptedException e) {
            System.out.println(name + ": stopped");
        }
    }
}
