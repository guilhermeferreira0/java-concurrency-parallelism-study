public class Synchronized_1 {
    static int counter = -1;


    public static void main(String[] args) {
        MyRunnable myRunnable = new MyRunnable();

        Thread t0 = new Thread(myRunnable);
        Thread t1 = new Thread(myRunnable);
        Thread t2 = new Thread(myRunnable);
        Thread t3 = new Thread(myRunnable);
        Thread t4 = new Thread(myRunnable);


        t0.start();
        t1.start();
        t2.start();
        t3.start();
        t4.start();

    }

    public static class MyRunnable implements Runnable {
        static final Object lock = new Object();
        static final Object lock2 = new Object();

//        @Override
//        public synchronized void run() {
//            counter++;
//            String name = Thread.currentThread().getName();
//            System.out.println("Thread is running. name: " + name + " counter: " + counter);
//        }
        @Override
        public synchronized void run() {
            synchronized (lock) {
                counter++;
                String name = Thread.currentThread().getName();
                System.out.println("Thread is running. name: " + name + " counter: " + counter);
            }
            synchronized (lock2) {
                counter++;
                String name = Thread.currentThread().getName();
                System.out.println("Thread is running. name: " + name + " counter: " + counter);
            }
        }


    }
}
