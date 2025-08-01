import org.w3c.dom.ls.LSOutput;

import java.util.concurrent.*;

public class CyclicBarrier_2 {

    private static BlockingQueue<Double> queue = new LinkedBlockingDeque<>();

    // (432*3) + (3^14) + (45*127/12)
    public static void main(String[] args) {
        Runnable rfinal = () -> {
            System.out.println("Somando Tudo");
            double result = 0;
            result += queue.poll();
            result += queue.poll();
            result += queue.poll();
            System.out.println("Resultado: " + result);
        };

        CyclicBarrier cyclicBarrier = new CyclicBarrier(3, rfinal);
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        Runnable r1 = () -> {
            queue.add(432d*3d);
            System.out.println(432d*3d);
            await(cyclicBarrier);
        };
        Runnable r2 = () -> {
            queue.add(Math.pow(3d, 14d));
            System.out.println(Math.pow(3d, 14d));
            await(cyclicBarrier);
        };
        Runnable r3 = () -> {
            queue.add(42d*127d/12d);
            System.out.println(42d*127d/12d);
            await(cyclicBarrier);
        };

        executorService.submit(r1);
        executorService.submit(r2);
        executorService.submit(r3);

        executorService.shutdown();
    }

    private static void await(CyclicBarrier cyclicBarrier) {
        try {
            cyclicBarrier.await();
        } catch (InterruptedException | BrokenBarrierException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
