public class BlockCounter {
    static class Account {
        private int balance = 0;
        public void deposit(int amount) {
            int fee = amount / 100;
            synchronized (this) {
                balance = balance + amount - fee;
            }
        }
        public int getBalance() { return balance; }
    }

    public static void main(String[] args) throws InterruptedException {
        Account account = new Account();
        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) account.deposit(100);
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
