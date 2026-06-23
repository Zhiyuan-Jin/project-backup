package pgdp.upa;

// This class does not do anything meaningful.
// Do not change or run it!
// It is just here to make sure you get a compilation error locally if
// you change a method signature or class name incorrectly.
// This will prevent you from making mistakes that would lead to
// compilation failures on tests!

public class SanityCheck {

    private static class SubExplorer extends Explorer {
        SubExplorer() {
            super(new HauntedHouse(new int[][]{}));
            wayDescription = new IntegerStack();
            visited = new boolean[]{};
            house = new HauntedHouse(new int[][]{});
        }
    }

    private static class SubHauntedHause extends HauntedHouse {
        SubHauntedHause() {
            super(new int[][]{});
            rooms = new int[][]{};
            currentRoom = 0;
        }
    }

    static void isBoolean(boolean b) {}
    static void isInt(int i) {}
    static void isIntegerQueue(IntegerQueue i) {}
    static void isIntArray(int[] i) {}

    public static void main(String[] args) {
        HauntedHouse h = new HauntedHouse(new int[][]{});
        isIntArray(h.getConnectedRooms());
        isInt(h.currentRoom);
        h.gotoRoom(0);
        isInt(h.getCurrentRoom());

        Explorer e = new Explorer(h);
        isBoolean(e.escapeEasy());
        isBoolean(e.escape());
        isBoolean(e.escapeWithDescription());
        isIntegerQueue(e.getUnvisited(new int[]{}));
        isIntArray(e.getWayDescription());

        IntegerQueue q = new IntegerQueue();
        q.enqueue(0);
        isInt(q.dequeue());
        isInt(q.size());
        isBoolean(q.isEmpty());

        IntegerStack s = new IntegerStack();
        s.push(0);
        isInt(s.peek());
        isInt(s.pop());
        isInt(s.size());
        isBoolean(s.isEmpty());
    }

}
