package pgdp.saleuine;

public class PinguFood {
	// TODO
    private int age;
    private int weight;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public PinguFood(int age, int weight) {
        this.age = age;
        this.weight = weight;
    }

    public boolean isEdible(){
        return false;
    }

    @Override
    public String toString() {
        return "Alter: " + age + " Jahre, Gewicht: " + weight + "g";
    }
}
