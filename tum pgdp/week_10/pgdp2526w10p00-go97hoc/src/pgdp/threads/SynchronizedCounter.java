package pgdp.threads;

public class SynchronizedCounter extends Thread {
    private static int count = 0;
    private static final Object lock = new Object();

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            synchronized (lock) {
               count++;
            }
        }
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedCounter counter1 = new SynchronizedCounter();
        SynchronizedCounter counter2 = new SynchronizedCounter();

        counter1.start();
        counter2.start();

        counter1.join();
        counter2.join();

        // Erwartet: 2000, Actual: ...?
        System.out.println("Final Counter Value: " + counter1.getCount());
    }
}
