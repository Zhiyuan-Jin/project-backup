package pgdp.upa;

// DO NOT CHANGE THIS CLASS
public class PenguinFood {
    private final String name;
    private final double calories;

    public PenguinFood(String name, double calories) {
        this.name = name;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public double getCalories() {
        return calories;
    }

    @Override
    public String toString() {
        return getName();
    }
}
