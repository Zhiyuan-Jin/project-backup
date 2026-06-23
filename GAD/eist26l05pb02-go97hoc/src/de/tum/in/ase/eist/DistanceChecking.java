package de.tum.in.ase.eist;

// This class checks whether the given distance is valid
public class DistanceChecking {
    public static void checkDistance(double distance) {
        if (distance <= 0) {
            throw new IllegalArgumentException(Delivery.ILLEGAL_DISTANCE_MESSAGE);
        }
    }
}
