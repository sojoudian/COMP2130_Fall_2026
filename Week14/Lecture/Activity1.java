public class Activity1 {
    public static void main(String[] args) {
        Runnable task = () -> {
            String name = Thread.currentThread().getName();
            for (int i = 1; i <= 2; i++) {
                System.out.println(name + " " + i);
            }
        };
        Thread a = new Thread(task, "A");
        Thread b = new Thread(task, "B");
        a.run();
        b.run();
        System.out.println("main ends");
    }
}
