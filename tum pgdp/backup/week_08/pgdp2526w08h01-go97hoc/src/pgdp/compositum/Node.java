package pgdp.compositum;

public abstract class Node {
    public abstract Node add(int value);
    public abstract int getSize();
    public abstract String toString();
    public abstract Node addAt(int index, int value);
    public abstract Node removeAt(int index);
    public abstract int get(int index);
    public abstract boolean contains(int value);
    public abstract Node addSorted(int value, String sorted);
    public abstract Node reverse(Node acc);
}
