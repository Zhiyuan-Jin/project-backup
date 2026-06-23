package pgdp.compositum;

public class EndNode extends Node {
    @Override
    public Node add(int value) {
        return new DataNode(value, this);
    }

    @Override
    public int getSize() {
        return 0;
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
    public Node addSorted(int value, String sorted) {
        return null;
    }

    // TODO Task 7
    @Override
    public Node reverse(Node acc) {
        return null;
    }
}
