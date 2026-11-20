package io.github.cleverelevator.ui;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Objects;

/**
 * Command-line user interface for requesting an elevator from a fixed installation floor.
 */
public class UserInterfaceCli {
    private final int installationFloor;
    private final ElevatorDispatchClient dispatchClient;
    private final BufferedReader input;
    private final PrintStream output;

    public UserInterfaceCli(int installationFloor, ElevatorDispatchClient dispatchClient, BufferedReader input, PrintStream output) {
        this.installationFloor = installationFloor;
        this.dispatchClient = Objects.requireNonNull(dispatchClient, "dispatchClient cannot be null");
        this.input = Objects.requireNonNull(input, "input cannot be null");
        this.output = Objects.requireNonNull(output, "output cannot be null");
    }

    /**
     * Parses the installation floor from positional or flag CLI arguments (e.g., "0", "--floor 0", "-f 0").
     */
    public static int parseInstallationFloor(String[] args) {
        if (args == null || args.length == 0) {
            throw new IllegalArgumentException("Installation floor argument is required (e.g., 0 or --floor 0).");
        }

        String rawFloor;
        if (args.length >= 2 && ("--floor".equals(args[0]) || "-f".equals(args[0]))) {
            rawFloor = args[1];
        } else {
            rawFloor = args[0];
        }

        try {
            return Integer.parseInt(rawFloor.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid installation floor: " + rawFloor, e);
        }
    }

    /**
     * Runs the interactive console loop until the user quits or input stream ends.
     */
    public void run() throws IOException {
        output.println("Installation floor: " + installationFloor);
        while (true) {
            output.print("Enter destination floor (or 'q' to quit): ");
            output.flush();

            String line = input.readLine();
            if (line == null || "q".equalsIgnoreCase(line.trim())) {
                output.println("Exiting user interface.");
                break;
            }

            String trimmed = line.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            // Validate integer destination floor input
            final int destinationFloor;
            try {
                destinationFloor = Integer.parseInt(trimmed);
            } catch (NumberFormatException e) {
                output.println("Please enter a valid integer floor number.");
                continue;
            }

            // Avoid unnecessary dispatch request when source and destination are identical
            if (destinationFloor == installationFloor) {
                output.println("Destination floor is the same as installation floor (" + installationFloor + ").");
                continue;
            }

            try {
                var response = dispatchClient.requestElevator(installationFloor, destinationFloor);
                output.println("Assigned elevator: " + response.getAssignedElevator());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                output.println("Request interrupted.");
                break;
            } catch (IOException e) {
                output.println("Error communicating with central system: " + e.getMessage());
            }
        }
    }
}