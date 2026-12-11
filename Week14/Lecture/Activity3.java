public class Activity3 {
    static class Account { int id; Account(int id) { this.id = id; } }
    static void pause() {
        try { Thread.sleep(100); } catch (InterruptedException e) { }
    }
    static void transfer(Account from, Account to) {
        synchronized (from) {
            pause();
            synchronized (to) { System.out.println("done"); }
        }
    }
    public static void main(String[] args) {
        Account x = new Account(1), y = new Account(2);
        new Thread(() -> transfer(x, y)).start();
        new Thread(() -> transfer(y, x)).start();
    }
}
