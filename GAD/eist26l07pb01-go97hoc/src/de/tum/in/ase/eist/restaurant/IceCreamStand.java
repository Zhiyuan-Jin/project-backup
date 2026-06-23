package de.tum.in.ase.eist.restaurant;

public class IceCreamStand extends Dishes {

    private final String name = "IceCreamStand";

    public void makeDish() {
        System.out.println("Your Ice Cream has been made!");
    }

    public void serveDish() {
        if(!Table.currentTableRepresentation.equals(Table.cleanTableRepresentation)) {
            Table.cleanTable();
        }
        if(Table.areCandlesLighted == false) {
            Table.lightCandles();
        }
        if(Table.waterLevel == 0.5 || Table.waterLevel < 0.5) {
            Table.fillWater();
        }
        Table.readDaysMenu();
        Table.askForFurtherRequests();
    }

    public String getName() {
        return name;
    }

}
