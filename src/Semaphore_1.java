import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class Semaphore_1 {

    private static final Semaphore semaphore = new Semaphore(3);

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newCachedThreadPool();

        Runnable r1 = () -> {
            String threadName = Thread.currentThread().getName();
            int user = new Random().nextInt(10000);

            acquire();

            System.out.println(threadName + " | USER: " + user);

            sleep();

            semaphore.release();
        };

        for (int i = 0; i < 500; i++) {
            executorService.execute(r1);
        }

        executorService.shutdown();
    }

    public static void acquire() {
        try {
            semaphore.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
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
