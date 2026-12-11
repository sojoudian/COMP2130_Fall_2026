public class TicketBooths {
    public static void main(String[] args) throws InterruptedException {
        Thread one = new Thread(new SaleTask(), "Booth 1");
        Thread two = new Thread(new SaleTask(), "Booth 2");
        one.start();
        two.start();
        one.join();
        two.join();
        System.out.println("All booths are closed.");

        TicketCounter counter = new TicketCounter();
        Runnable sales = () -> {
            for (int i = 0; i < 100000; i++) {
                counter.sell();
            }
        };
        Thread three = new Thread(sales);
        Thread four = new Thread(sales);
        three.start();
        four.start();
        three.join();
        four.join();
        System.out.println("Tickets sold: " + counter.getSold());

        Object seats = new Object();
        Object payment = new Object();
        Thread five = new Thread(new BookTask(seats, payment), "Booth 1");
        Thread six = new Thread(new BookTask(seats, payment), "Booth 2");
        System.out.println(five.getState());
        five.start();
        six.start();
        five.join();
        six.join();
        System.out.println(five.getState());
    }
}

class BookTask implements Runnable {
    private Object firstLock;
    private Object secondLock;

    BookTask(Object firstLock, Object secondLock) {
        this.firstLock = firstLock;
        this.secondLock = secondLock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            synchronized (firstLock) {
                Thread.sleep(100);
                synchronized (secondLock) {
                    System.out.println(name + " booked a seat");
                }
            }
        } catch (InterruptedException e) {
            System.out.println(name + " stopped");
        }
    }
}

class TicketCounter {
    private int sold = 0;

    public synchronized void sell() {
        sold = sold + 1;
    }

    public int getSold() {
        return sold;
    }
}

class SaleTask implements Runnable {
    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println(name + " sold ticket " + i);
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            System.out.println(name + " stopped");
        }
    }
}
