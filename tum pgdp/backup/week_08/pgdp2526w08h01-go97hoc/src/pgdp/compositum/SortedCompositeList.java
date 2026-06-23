package pgdp.compositum;

public class SortedCompositeList extends CompositeList {
    protected String sorting;

    public SortedCompositeList() {
        super();
        this.sorting = "ASCENDING";
    }

    public String getSorting() {
        return sorting;
    }

    // TODO Task 6
    @Override
    public void add(int value) {
        super.add(value);
    }

    // TODO Task 6
    @Override
    public void addAt(int index, int value) {
        super.add(value);
    }

    // TODO Task 7
    public void reverse() {

    }
}
