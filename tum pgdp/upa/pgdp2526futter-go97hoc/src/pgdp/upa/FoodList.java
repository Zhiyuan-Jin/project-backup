package pgdp.upa;

import java.util.LinkedList;
import java.util.List;

// DO NOT CHANGE THIS CLASS
public class FoodList {
    private final List<PenguinFood> list;

    public FoodList() {
        this.list = new LinkedList<>();
    }

    public int length() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public void clear() {
        this.list.clear();
    }

    public void add(PenguinFood value) {
        this.list.add(value);
    }

    public void add(int index, PenguinFood value) {
        if (index < 0 || list.size() < index) {
            return;
        }

        this.list.add(index, value);
    }

    public PenguinFood get(int index) {
        if (index < 0 || list.size() <= index) {
            return null;
        }

        return list.get(index);
    }

    public void remove(int index) {
        if (index < 0 || list.size() <= index) {
            return;
        }

        list.remove(index);
    }

    @Override
    public String toString() {
        return list.toString().replace("[", "").replace("]", "");
    }
}
