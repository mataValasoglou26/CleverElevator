package io.github.cleverelevator.ui;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import io.github.cleverelevator.common.NetworkConfig;

/**
 * Application entry point for the command-line user interface.
 */
public class MainApp {
    public static void main(String[] args) throws IOException {
        // Parse installation floor and wire network configuration, REST client, and CLI loop
        int installationFloor = UserInterfaceCli.parseInstallationFloor(args);
        NetworkConfig networkConfig = new NetworkConfig();
        ElevatorDispatchClient client = new ElevatorDispatchClient(networkConfig);
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        new UserInterfaceCli(installationFloor, client, reader, System.out).run();
    }
}