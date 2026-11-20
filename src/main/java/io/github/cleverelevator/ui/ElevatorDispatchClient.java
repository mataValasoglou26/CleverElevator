package io.github.cleverelevator.ui;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Objects;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.cleverelevator.common.NetworkConfig;
import io.github.cleverelevator.common.UserRequestDto;
import io.github.cleverelevator.common.UserResponseDto;

public class ElevatorDispatchClient {
    private static final String REQUESTS_PATH = "/api/v1/central/requests";

    private final NetworkConfig networkConfig;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public ElevatorDispatchClient(NetworkConfig networkConfig) {
        this(
            networkConfig,
            HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build(),
            new ObjectMapper()
        );
    }

    public ElevatorDispatchClient(NetworkConfig networkConfig, HttpClient httpClient, ObjectMapper objectMapper) {
        this.networkConfig = Objects.requireNonNull(networkConfig, "networkConfig cannot be null");
        this.httpClient = Objects.requireNonNull(httpClient, "httpClient cannot be null");
        this.objectMapper = Objects.requireNonNull(objectMapper, "objectMapper cannot be null");
    }

    public UserResponseDto requestElevator(int sourceFloor, int destinationFloor) throws IOException, InterruptedException {
        UserRequestDto requestDto = new UserRequestDto();
        requestDto.setSourceFloor(sourceFloor);
        requestDto.setDestinationFloor(destinationFloor);

        String requestBody = objectMapper.writeValueAsString(requestDto);
        URI endpoint = URI.create(networkConfig.getCentralUrl() + REQUESTS_PATH);

        HttpRequest httpRequest = HttpRequest.newBuilder(endpoint)
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(requestBody))
            .build();

        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException("Central system returned HTTP " + response.statusCode() + ": " + response.body());
        }

        return objectMapper.readValue(response.body(), UserResponseDto.class);
    }
}