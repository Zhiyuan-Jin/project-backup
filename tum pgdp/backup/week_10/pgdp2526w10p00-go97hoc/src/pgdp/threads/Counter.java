package pgdp.threads;

public class Counter extends Thread {

    private static int count = 0;

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            count++;
        }
    }

    public int getCount() {
        return count;
    }
    public static void main(String[] args) throws InterruptedException {
        Counter counter1 = new Counter();
        Counter counter2 = new Counter();

        counter1.start();
        counter2.start();

        counter1.join();
        counter2.join();

        // Erwartet: 2000, Actual: ...?
        System.out.println("Final Counter Value: " + counter1.getCount());
    }
}
