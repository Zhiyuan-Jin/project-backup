package pgdp.threads;

public class Greeter extends Thread {

    private final String name;

    public Greeter(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println("Hello from " + name);
    }
}
