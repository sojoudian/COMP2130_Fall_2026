import java.util.concurrent.locks.ReentrantLock;

public class LockCounter {
    static class Account {
        private final ReentrantLock lock = new ReentrantLock();
        private int balance = 0;
        public void deposit() {
            lock.lock();
            try {
                balance = balance + 1;
            } finally {
                lock.unlock();
            }
        }
        public int getBalance() { return balance; }
    }

    public static void main(String[] args) throws InterruptedException {
        Account account = new Account();
        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) account.deposit();
        };
        Thread first = new Thread(task);
        Thread second = new Thread(task);
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println(account.getBalance());
    }
}
