import java.util.Random;
import java.util.concurrent.*;

public class Executors_Scheduled {
    public static void main(String[] args) {
        ScheduledExecutorService exec = Executors.newScheduledThreadPool(3);

//        ScheduledFuture<String> future = exec.schedule(new Tarefa(), 2, TimeUnit.SECONDS);
//        try {
//            System.out.println(future.get());
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        } finally {
//            exec.shutdown();
//        }

//        exec.schedule(new TarefaRun(), 1, TimeUnit.SECONDS);
//        exec.scheduleAtFixedRate(new TarefaRun(), 0, 1, TimeUnit.SECONDS);
        exec.scheduleWithFixedDelay(new TarefaRun(), 0, 1, TimeUnit.SECONDS);

//        exec.shutdown();
    }

    public static class Tarefa implements Callable<String> {
        @Override
        public String call() throws Exception {
            String name = Thread.currentThread().getName();
            new Random().nextInt(1000);
            int nextInt = new Random().nextInt(1000);

            return name + " Hello, World! " + nextInt;
        }
    }

    public static class TarefaRun implements Runnable {
        @Override
        public void run() {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            String name = Thread.currentThread().getName();
            new Random().nextInt(1000);
            int nextInt = new Random().nextInt(1000);

            System.out.println(name + " Hello, World! " + nextInt);
        }
    }
}
