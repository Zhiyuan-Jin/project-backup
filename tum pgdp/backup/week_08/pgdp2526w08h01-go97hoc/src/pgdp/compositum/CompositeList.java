package pgdp.compositum;

public class CompositeList {
    protected Node head;

    public CompositeList() {
        this.head = new EndNode();
    }

    public int getSize() {
        return head.getSize();
    }

    public void add(int value) {
        this.head = head.add(value);
    }

    // TODO Task 1
    @Override
    public String toString() {
        return "";
    }

    // TODO Task 2
    public void addAt(int index, int value) {
    }

    // TODO Task 3
    public void removeAt(int index) {
    }

    // TODO Task 4
    public int get(int index) {
        return 0;
    }

    // TODO Task 5
    public boolean contains(int value) {
        return false;
    }
}
