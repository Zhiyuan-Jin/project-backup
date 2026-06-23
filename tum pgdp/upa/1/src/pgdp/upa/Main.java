package pgdp.upa;


import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        HauntedHouse easyEscapable = new HauntedHouse(new int[][]{
                {2, 3}, // Rooms 2, 3 are accessible from Room 0
                {}, // No rooms are accessible from Room 1
                {}, // No rooms are accessible from Room 2
                {1} // Room 1 is accessible from Room 3
        });
        System.out.println("Can the penguins escape? - "
                + new Explorer(easyEscapable).escapeEasy());

        HauntedHouse easyNonEscapable = new HauntedHouse(new int[][] {
                {2},
                {},
                {3},
                {}
        });
        System.out.println("Can the penguins escape? - "
                + new Explorer(easyNonEscapable).escapeEasy());

        HauntedHouse escapableWithLoops = new HauntedHouse(new int[][] {
                {2},
                {},
                {0, 3},
                {1},
        });
        Explorer explorer = new Explorer(escapableWithLoops);
        System.out.println("Can the penguins escape? - "
                + explorer.escapeWithDescription());
        int[] wayDescription = explorer.getWayDescription();
        System.out.println("Path to Exit: " + Arrays.toString(wayDescription));
    }
}