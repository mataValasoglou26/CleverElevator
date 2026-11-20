package io.github.cleverelevator.ui;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.cleverelevator.common.NetworkConfig;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class UserInterfaceCliTest {

    @Test
    void parsesInstallationFloorFromPositionalOrFlagArgument() {
        assertEquals(0, UserInterfaceCli.parseInstallationFloor(new String[]{"0"}));
        assertEquals(5, UserInterfaceCli.parseInstallationFloor(new String[]{"--floor", "5"}));
        assertEquals(-1, UserInterfaceCli.parseInstallationFloor(new String[]{"-f", "-1"}));
        assertThrows(IllegalArgumentException.class, () -> UserInterfaceCli.parseInstallationFloor(new String[]{}));
        assertThrows(IllegalArgumentException.class, () -> UserInterfaceCli.parseInstallationFloor(new String[]{"abc"}));
    }

    @Test
    void sendsRequestAndDisplaysAssignedElevator() throws Exception {
        @SuppressWarnings("unchecked")
        HttpResponse<String> mockResponse = mock(HttpResponse.class);
        when(mockResponse.statusCode()).thenReturn(200);
        when(mockResponse.body()).thenReturn("{\"status\":200,\"assignedElevator\":\"B\"}");

        HttpClient mockHttpClient = mock(HttpClient.class);
        when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
            .thenReturn(mockResponse);

        NetworkConfig config = new NetworkConfig("localhost", 8080, 8081, 8100);
        ElevatorDispatchClient client = new ElevatorDispatchClient(config, mockHttpClient, new ObjectMapper());

        BufferedReader reader = new BufferedReader(new StringReader("7\nq\n"));
        ByteArrayOutputStream outBytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outBytes, true, StandardCharsets.UTF_8);

        UserInterfaceCli cli = new UserInterfaceCli(2, client, reader, out);
        cli.run();

        String printed = outBytes.toString(StandardCharsets.UTF_8);
        assertTrue(printed.contains("Assigned elevator: B"));
    }

    @Test
    void clientThrowsWhenCentralReturnsErrorStatus() throws Exception {
        @SuppressWarnings("unchecked")
        HttpResponse<String> mockResponse = mock(HttpResponse.class);
        when(mockResponse.statusCode()).thenReturn(400);
        when(mockResponse.body()).thenReturn("Bad request");

        HttpClient mockHttpClient = mock(HttpClient.class);
        when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
            .thenReturn(mockResponse);

        NetworkConfig config = new NetworkConfig("localhost", 8080, 8081, 8100);
        ElevatorDispatchClient client = new ElevatorDispatchClient(config, mockHttpClient, new ObjectMapper());

        assertThrows(IOException.class, () -> client.requestElevator(0, 5));
    }
}