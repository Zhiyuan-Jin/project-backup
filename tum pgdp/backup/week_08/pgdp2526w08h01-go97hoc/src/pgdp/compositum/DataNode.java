package pgdp.compositum;

public class DataNode extends Node {

    private int data;
    private Node next;

    public DataNode(int data, Node next) {
        this.data = data;
        this.next = next;
    }

    public int getData() {
        return data;
    }

    public Node getNext() {
        return next;
    }

    @Override
    public Node add(int value) {
        this.next = next.add(value);
        return this;
    }

    @Override
    public int getSize() {
        return 1 + next.getSize();
    }

    // TODO Task 1
    @Override
    public String toString() {
        return "";
    }

    // TODO Task 2
    @Override
    public Node addAt(int index, int value) {
        return null;
    }

    // TODO Task 3
    @Override
    public Node removeAt(int index) {
        return null;
    }

    // TODO Task 4
    @Override
    public int get(int index) {
        return 0;
    }

    // TODO Task 5
    @Override
    public boolean contains(int value) {
        return false;
    }

    // TODO Task 6
    @Override
    public Node addSorted(int value, String sorting) {
        return null;
    }

    // TODO Task 7
    @Override
    public Node reverse(Node acc) {
        return null;
    }
}
