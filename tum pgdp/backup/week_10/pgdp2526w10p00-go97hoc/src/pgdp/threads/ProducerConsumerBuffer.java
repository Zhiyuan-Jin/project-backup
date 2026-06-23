package pgdp.threads;

public class ProducerConsumerBuffer {
    private boolean isAvailable = false;

    public synchronized void produce() throws InterruptedException {
        while (isAvailable) {
            wait(); // Wait until the resource is consumed
        }
        System.out.println("Produced an item");
        isAvailable = true;
        notify(); // Notify the consumer
    }

    public synchronized void consume() throws InterruptedException {
        while (!isAvailable) {
            wait(); // Wait until the resource is produced
        }
        System.out.println("Consumed an item");
        isAvailable = false;
        notify(); // Notify the producer
    }

    public static void main(String[] args) {
        ProducerConsumerBuffer resource = new ProducerConsumerBuffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    resource.produce();
                    Thread.sleep(100); // Simulate production time
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    resource.consume();
                    Thread.sleep(150); // Simulate consumption time
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}
