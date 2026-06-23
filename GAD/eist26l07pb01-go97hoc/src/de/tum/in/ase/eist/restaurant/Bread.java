package de.tum.in.ase.eist.restaurant;

public class Bread extends Dishes {

    private final String name = "Bread";

    public void makeDish() {
        System.out.println("Your Bread has been made!");
    }

    public void serveDish() {
        if (!Table.currentTableRepresentation.equals(Table.cleanTableRepresentation)) {
            Table.cleanTable();
        }

        if (!Table.areCandlesLighted) {
            Table.lightCandles();
        }

        if (Table.waterLevel <= 0.5) {
            Table.fillWater();
        }
    }

    public String getName() {
        return name;
    }
}
