package pgdp.threads;

public class SynchronizedCounter2 extends Thread {
    private static final Count count = new Count();
    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            synchronized (count) {
                count.increment();
            }
        }
    }

    public int getCount() {
        return count.getCount();
    }

    private static class Count {
        private int count = 0;
        public void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedCounter2 counter1 = new SynchronizedCounter2();
        SynchronizedCounter2 counter2 = new SynchronizedCounter2();

        counter1.start();
        counter2.start();

        counter1.join();
        counter2.join();

        // Erwartet: 2000, Actual: ...?
        System.out.println("Final Counter Value: " + counter1.getCount());
    }
}
