package com.example.nearestpicker.place;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;


@Service
public class PlaceService {
    private final PlaceRepository repo;


    public PlaceService(PlaceRepository repo) { this.repo = repo; }


    public List<PlaceDistanceDto> nearest(double lat, double lng, Category category, int limit) {
        var rows = repo.callNearestFunction(lat, lng, category.name(), Math.max(1, Math.min(limit, 200)));
        List<PlaceDistanceDto> list = new ArrayList<>();
        for (Object[] r : rows) {
// Function returns: id, name, category, latitude, longitude, distance_meters
            Long id = ((Number) r[0]).longValue();
            String name = (String) r[1];
            Category cat = Category.valueOf((String) r[2]);
            double latitude = ((Number) r[3]).doubleValue();
            double longitude = ((Number) r[4]).doubleValue();
            double distance = ((Number) r[5]).doubleValue();
            list.add(new PlaceDistanceDto(id, name, cat, latitude, longitude, distance));
        }
        return list;
    }
}