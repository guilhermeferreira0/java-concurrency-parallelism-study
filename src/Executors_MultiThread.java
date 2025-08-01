import java.util.List;
import java.util.Random;
import java.util.concurrent.*;

public class Executors_MultiThread {
    public static void main(String[] args) {
        ExecutorService executor = null;
        try {

//            executor = Executors.newFixedThreadPool(4);
            executor = Executors.newCachedThreadPool();
            Tarefa t1 = new Tarefa();
            Tarefa t2 = new Tarefa();
            Tarefa t3 = new Tarefa();
            Tarefa t4 = new Tarefa();

            List<Future<String>> list = executor.invokeAll(List.of(t1, t2, t3, t4));
            list.forEach(vl -> {
                try {
                    System.out.println(vl.get());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                }
            });

//            Future<String> f1 = executor.submit(new Tarefa());
//            Future<String> f2 = executor.submit(new Tarefa());
//            Future<String> f3 = executor.submit(new Tarefa());
//            System.out.println(f1.get());
//            System.out.println(f2.get());
//            System.out.println(f3.get());


        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            if (executor != null) {
                executor.shutdownNow();
            }
        }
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
}
