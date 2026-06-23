package pgdp.upa;

import java.util.Arrays;

public class DualStorage {
    protected PenguinFood[] array;
    protected FoodList list;

    protected int arrayElementCount;
    protected int listElementCount;

    protected int size() {
        return arrayElementCount + listElementCount;
    }

    // DO NOT CHANGE THIS CONSTRUCTOR
    public DualStorage(int n) {
        initialize(n);
    }

    // TODO 1
    public void initialize(int n) {
        if (n > 0) {
            PenguinFood[] i = new PenguinFood[n];
            for (int j = 0; j < n; j++) {
                i[j] = array[j];
            }
            array = i;
        }

    }

    // TODO 2
    public void add(PenguinFood value) {
        if (value == null) {
            return;
        } else {
            PenguinFood[] i = new PenguinFood[array.length + 1];
            for (int j = 0; j < array.length - 1; j++) {
                i[j] = array[j];
            }
            i[array.length] = value;
            array = i;
        }
    }

    // TODO 3
    public PenguinFood get(int index) {
        if (index == 0) {
            return null;
        } else {
            return array[index];
        }
    }

    // TODO 4
    public void remove() {
        if (array == null) {
            return;
        } else {
            PenguinFood[] i = new PenguinFood[array.length - 1];
            for (int j = 0; j < array.length - 1; j++) {
                i[j] = array[j];
            }
            array = i;
        }
    }

    // TODO 5
    public PenguinFood addToArray(PenguinFood[] arr, int index, PenguinFood value) {
        if (arr.length < index || index < 0) {
            return null;
        } else if (arr == null) {
            if (value == null) {
                return null;
            } else {
                PenguinFood[] i = new PenguinFood[arr.length + 1];
                for (int j = 0; j < arr.length - 1; j++) {
                    i[j] = arr[j];
                }
                i[arr.length] = value;
                arr = i;
                return arr[index];
            }
        } else {
            return null;

        }
    }

    // TODO 6
    public void add(int index, PenguinFood value) {
        if (array.length < index || index < 0) {
            return;
        } else {
            PenguinFood[] i = new PenguinFood[array.length + 1];
            for (int j = 0; j < index; j++) {
                i[j] = array[j];
            }
            i[index] = value;
            for (int k = index + 1; k < array.length + 1; k++) {
                i[k] = array[k + 1];
            }

            array = i;
        }
    }

    @Override
    public String toString() {
        return Arrays.toString(this.array) + " {" + this.list + "}";
    }
}