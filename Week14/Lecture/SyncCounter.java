public class SyncCounter {
    static class Account {
        private int balance = 0;
        public synchronized void deposit() { balance = balance + 1; }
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
