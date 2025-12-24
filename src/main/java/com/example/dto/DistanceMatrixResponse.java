package com.example.dto;

import java.util.List;

public record DistanceMatrixResponse
        (
                List<Row> rows
        ) {
}
