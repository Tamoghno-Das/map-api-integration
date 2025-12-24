package com.example.service.impl;

import com.example.dto.DistanceElement;
import com.example.dto.DistanceMatrixResponse;
import com.example.dto.DistanceResponse;
import com.example.service.MapService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class MapServiceImpl implements MapService
{

    private final RestClient restClient;

    @Value("${maps.api.base-url}")
    private String baseURL;

    @Value("${maps.api.key}")
    private String apiKey;

    @Override
    public DistanceResponse getDistance(String origin, String destination) {
        DistanceMatrixResponse matrixResponse =
                restClient.get()
                        .uri(uriBuilder ->
                                uriBuilder.path(baseURL)
                                        .queryParam("origins",origin)
                        .queryParam("destinations", destination)
                        .queryParam("key", apiKey)
                        .build())
                        .retrieve()
                .body(DistanceMatrixResponse.class);
        DistanceElement distanceElement = matrixResponse.rows().getFirst().elements().getFirst();

        return new DistanceResponse
                (
                        distanceElement.distance().text(),
                        distanceElement.travelDuration().text()
                );
    }
}
