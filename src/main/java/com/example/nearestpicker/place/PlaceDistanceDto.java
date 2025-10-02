package com.example.nearestpicker.place;

public record PlaceDistanceDto(
        Long id,
        String name,
        Category category,
        double latitude,
        double longitude,
        double distanceMeters
) {}
