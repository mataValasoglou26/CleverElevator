package io.github.cleverelevator.common;

public class FloorAccessRule {
    private final int[] restrictedFloors = { 4, 5 };

    // Checks if a floor is restricted.
    public boolean isRestricted(int floor) {
        for (int i = 0; i < restrictedFloors.length; i++) {
            if (restrictedFloors[i] == floor) {
                return true;
            }
        }
        return false;
    }

    // Checks passenger access.
    public boolean isAccessAllowed(int floor, boolean authorized) {
        if (isRestricted(floor) && !authorized) {
            return false;
        }
        return true;
    }

    // Validates access
    public void validateAccess(int floor, boolean authorized) {
        if (!isAccessAllowed(floor, authorized)) {
            throw new SecurityException(
                    " Access denied to floor " + floor);
        }
    }
}