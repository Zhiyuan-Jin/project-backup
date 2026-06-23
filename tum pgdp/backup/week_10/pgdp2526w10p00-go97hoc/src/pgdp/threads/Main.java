package pgdp.threads;


public class Main {
    public static void main(String[] args) throws InterruptedException {

        Thread hello = new Thread(() -> System.out.println("Hello"));

        Thread counter = new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                System.out.println(i);
            }
        });

        counter.start();

        try {
            counter.join();
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }


        Thread anotherCounter = new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                System.out.println(i);
            }
        });

        anotherCounter.start();

        anotherCounter.interrupt();


        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                System.out.println("I was sleeping and got interrupted");
            }
        });

        Thread myNameIs = new Thread(() -> {
            String name = Thread.currentThread().getName();
            System.out.println("My name is " + name);
        });

        myNameIs.start();
        myNameIs.join();

        System.out.println(Thread.currentThread().getName());
    }
}
