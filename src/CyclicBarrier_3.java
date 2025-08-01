import java.util.concurrent.*;

public class CyclicBarrier_3 {

    private static BlockingQueue<Double> queue = new LinkedBlockingDeque<>();

    private static ExecutorService executorService;
    private static Runnable r1;
    private static Runnable r2;
    private static Runnable r3;

    // (432*3) + (3^14) + (45*127/12)
    public static void main(String[] args) {
        Runnable sumarizacao = () -> {
            System.out.println("Somando Tudo");
            double result = 0;
            result += queue.poll();
            result += queue.poll();
            result += queue.poll();
            System.out.println("Resultado: " + result);
            System.out.println("-------------------");
            restart();
        };


        CyclicBarrier cyclicBarrier = new CyclicBarrier(3, sumarizacao);
        executorService = Executors.newFixedThreadPool(3);


        r1 = () -> {
            queue.add(432d*3d);
            await(cyclicBarrier);
        };
        r2 = () -> {
            queue.add(Math.pow(3d, 14d));
            await(cyclicBarrier);
        };
        r3 = () -> {
            queue.add(42d*127d/12d);
            await(cyclicBarrier);
        };

        restart();
//        executorService.shutdown();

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

    private static void restart() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        executorService.submit(r1);
        executorService.submit(r2);
        executorService.submit(r3);
    }
}
