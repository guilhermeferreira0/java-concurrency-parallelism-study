import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReentrantLock_2 {

    private static int i = -1;

    private static final ReadWriteLock lock = new ReentrantReadWriteLock();

    public static void main(String[] args) {
        ExecutorService executor = Executors.newCachedThreadPool();

        Runnable r1 = () -> {
            Lock writeLock = lock.writeLock();
            String name = Thread.currentThread().getName();
            System.out.println(name + " ESCREVENDO: " + i);
            i++;
            System.out.println(name + " ESCRITO: " + i);
            writeLock.unlock();
        };

        Runnable r2 = () -> {
            Lock readLock = lock.readLock();
            readLock.lock();
            System.out.println("LENDO: " + i);
            System.out.println("LIDO : " + i);
            readLock.unlock();
        };

        for (int i = 0; i < 6; i++) {
            executor.execute(r1);
            executor.execute(r2);
        }

        executor.shutdown();
    }
}
