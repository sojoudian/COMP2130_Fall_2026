public class Activity2 {
    static class Account {
        static int total = 0;
        public synchronized void deposit() { total = total + 1; }
    }

    static Thread make(Account account) {
        return new Thread(() -> {
            for (int i = 0; i < 100000; i++) account.deposit();
        });
    }

    public static void main(String[] args) throws InterruptedException {
        Thread first = make(new Account());
        Thread second = make(new Account());
        first.start(); second.start();
        first.join(); second.join();
        System.out.println(Account.total);
    }
}
