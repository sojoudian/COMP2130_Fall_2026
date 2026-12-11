import java.util.concurrent.locks.ReentrantLock;

public class UnlockFails {
    public static void main(String[] args) {
        ReentrantLock lock = new ReentrantLock();
        lock.unlock();
    }
}
