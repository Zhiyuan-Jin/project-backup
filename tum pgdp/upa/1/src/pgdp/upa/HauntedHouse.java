package pgdp.upa;

import java.util.Arrays;

public class HauntedHouse {
    // DO NOT MODIFY THIS CLASS

    protected int[][] rooms;
    protected int currentRoom;

    public HauntedHouse(int[][] rooms) {
        this.rooms = rooms;
        currentRoom = 0;
    }

    public int[] getConnectedRooms() {
        return Arrays.copyOf(rooms[currentRoom], rooms[currentRoom].length);
    }

    public void gotoRoom(int nextRoom) {
        for (int connectedRoom : getConnectedRooms()) {
            if (connectedRoom == nextRoom) {
                currentRoom = nextRoom;
                return;
            }
        }
        for (int connectedRoom : rooms[nextRoom]) {
            if (connectedRoom == currentRoom) {
                currentRoom = nextRoom;
                return;
            }
        }
    }

    public int numberOfRooms() {
        return rooms.length;
    }

    public int getCurrentRoom() {
        return currentRoom;
    }

    public static int getStartRoom() {
        return 0;
    }

    public static int getExitRoom() {
        return 1;
    }

    @Override
    public String toString() {
        return "HauntedHouse{ current room: " + getCurrentRoom()
                + ", connected to it: " + Arrays.toString(getConnectedRooms())
                + "}";
    }
}
