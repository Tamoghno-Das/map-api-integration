package com.example.service;

import com.example.dto.DistanceResponse;
import org.springframework.stereotype.Service;

public interface MapService
{
    DistanceResponse getDistance(String origin, String destination);
}
