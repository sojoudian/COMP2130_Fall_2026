public class FlagDemo {
    public static void main(String[] args) {
        Thread me = Thread.currentThread();
        System.out.println(me.isInterrupted());
        me.interrupt();
        System.out.println(me.isInterrupted());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(me.isInterrupted());
        }
    }
}
