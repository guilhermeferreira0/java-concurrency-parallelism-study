import java.util.Random;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Semaphore_2 {

    private static final Semaphore semaphore = new Semaphore(3);

    private static final AtomicInteger qtd = new AtomicInteger(0);

    public static void main(String[] args) {
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(501);

        Runnable r1 = () -> {
            String threadName = Thread.currentThread().getName();
            int user = new Random().nextInt(10000);
            boolean isValid = false;

            qtd.incrementAndGet();
            while (!isValid) {
                isValid = tryAcquire();
            }
            qtd.decrementAndGet();

            System.out.println(threadName + " | USER: " + user);

            sleep();

            semaphore.release();
        };

        Runnable r2 = () -> {
            System.out.println(qtd.get());

        };

        for (int i = 0; i < 500; i++) {
            executorService.execute(r1);
        }
        executorService.scheduleAtFixedRate(r2, 0, 100, TimeUnit.SECONDS);

//        executorService.shutdown();
    }

    public static boolean tryAcquire() {
        try {
            return semaphore.tryAcquire(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
        return false;
    }

    public static void sleep() {

        // sleep to one or six seconds
        try {
            int temp = new Random().nextInt(6);
            temp++;
            Thread.sleep(1000 * temp);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }
}
