package de.tum.in.ase.eist.restaurant;

public class FoodPalace {
    private SaladBar saladBar;
    private Curry curry;
    private IceCreamStand iceCreamStand;

    public FoodPalace(SaladBar saladBar, Curry curry, IceCreamStand iceCreamStand) {
        this.saladBar = saladBar;
        this.curry = curry;
        this.iceCreamStand = iceCreamStand;
    }

    public void makeSalad() {
        saladBar.makeDish();
    }

    public void makeCurry() {
        curry.makeDish();
    }

    public void makeIceCream() {
        iceCreamStand.makeDish();
    }

    public SaladBar getSaladBar() {
        return saladBar;
    }

    public Curry getCurry() {
        return curry;
    }

    public IceCreamStand getIceCreamStand() {
        return iceCreamStand;
    }
}
