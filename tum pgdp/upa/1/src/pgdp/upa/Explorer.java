package pgdp.upa;

public class Explorer {

    // Do not  change the field declarations:
    protected IntegerStack wayDescription;
    protected boolean[] visited;
    protected HauntedHouse house;

    public Explorer(HauntedHouse house) {
        this.house = house;
        visited = new boolean[house.numberOfRooms()];
        wayDescription = new IntegerStack();
    }

    public boolean escapeEasy() {
        // TODO

        return false;
    }

    public boolean escape() {
        // TODO
        return false;
    }

    public boolean escapeWithDescription() {
        // TODO
        return false;
    }

    public IntegerQueue getUnvisited(int[] nextRooms) {
        // TODO
        return new IntegerQueue();
    }

    public int[] getWayDescription() {
        // TODO
        return new int[]{};
    }

}
