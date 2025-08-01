import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Synchronized_2 {

    private static List<String> list = new ArrayList<String>();

    public static void main(String[] args) throws InterruptedException {

        MyRunnable myRunnable = new MyRunnable();

        Thread t0 = new Thread(myRunnable);
        Thread t1 = new Thread(myRunnable);
        Thread t2 = new Thread(myRunnable);

        t0.start();
        t1.start();
        t2.start();

        Thread.sleep(500);
        System.out.println(list);
    }

    public static class MyRunnable implements Runnable {
        @Override
        public void run() {
            list.add(Thread.currentThread().getName());
        }
    }
}
