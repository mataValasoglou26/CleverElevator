package io.github.cleverelevator.ui;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.cleverelevator.common.NetworkConfig;
import io.github.cleverelevator.common.UserRequestDto;
import io.github.cleverelevator.common.UserResponseDto;

/**
 * REST client responsible for sending elevator dispatch requests to the central controller.
 */
public class ElevatorDispatchClient {
    private static final String REQUESTS_PATH = "/api/v1/central/requests";

    private final NetworkConfig networkConfig;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public ElevatorDispatchClient(NetworkConfig networkConfig) {
        this(networkConfig, HttpClient.newHttpClient(), new ObjectMapper());
    }

    public ElevatorDispatchClient(NetworkConfig networkConfig, HttpClient httpClient, ObjectMapper objectMapper) {
        this.networkConfig = Objects.requireNonNull(networkConfig, "networkConfig cannot be null");
        this.httpClient = Objects.requireNonNull(httpClient, "httpClient cannot be null");
        this.objectMapper = Objects.requireNonNull(objectMapper, "objectMapper cannot be null");
    }

    /**
     * Sends a source and destination floor request to the central dispatch service
     * and returns the assigned elevator response.
     */
    public UserResponseDto requestElevator(int sourceFloor, int destinationFloor) throws IOException, InterruptedException {
        UserRequestDto requestDto = new UserRequestDto();
        requestDto.setSourceFloor(sourceFloor);
        requestDto.setDestinationFloor(destinationFloor);

        // Serialize request DTO into JSON payload
        String requestBody = objectMapper.writeValueAsString(requestDto);
        URI targetUri = URI.create(networkConfig.getCentralUrl() + REQUESTS_PATH);

        HttpRequest httpRequest = HttpRequest.newBuilder(targetUri)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException("Central dispatch returned HTTP status " + response.statusCode() + ": " + response.body());
        }

        // Deserialize JSON response into UserResponseDto
        return objectMapper.readValue(response.body(), UserResponseDto.class);
    }
}