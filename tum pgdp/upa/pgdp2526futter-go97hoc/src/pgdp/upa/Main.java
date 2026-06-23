package pgdp.upa;

public class Main {
    public static void main(String[] args) {
        // you can test your code here
        DualStorage dualStorage = new DualStorage(2);

        dualStorage.add(new PenguinFood("Deluxe Pingu", 200));
        dualStorage.add(new PenguinFood("Fish and Chips", 600));
        dualStorage.add(new PenguinFood("Fresh Lifestyle", 100));

        System.out.println(dualStorage);
    }
}
