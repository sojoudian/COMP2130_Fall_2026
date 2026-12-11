public class PrintTask {
    static class Hello implements Runnable {
        @Override
        public void run() {
            System.out.println("Hi from a class");
        }
    }

    public static void main(String[] args) {
        Runnable classTask = new Hello();
        Runnable lambdaTask = () -> System.out.println("Hi from a lambda");
        classTask.run();
        lambdaTask.run();
    }
}
