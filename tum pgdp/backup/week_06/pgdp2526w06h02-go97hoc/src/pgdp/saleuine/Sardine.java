package pgdp.saleuine;

public class Sardine extends PinguFood{
    private static final int MIN_AGE = 1;
    private static final int MIN_WEIGHT = 100;
    private static final int MIN_LENGTH = 14;
    private int length;

    public Sardine(int age, int weight, int length) {
        super(age, weight);
        this.length = length;
    }
    @Override
    public boolean isEdible() {
        return getAge()>=MIN_AGE&&getWeight()>=MIN_WEIGHT&&length>=MIN_LENGTH;
    }

    @Override
    public String toString() {
        return "Sardine(" + super.toString() + ", Länge: " + length + ")";
    }

    public int getLength() {
        return length;
    }
}
