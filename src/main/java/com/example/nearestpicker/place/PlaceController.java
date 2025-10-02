package com.example.nearestpicker.place;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/places")
public class PlaceController {
    private final PlaceService service;


    public PlaceController(PlaceService service) { this.service = service; }


    @GetMapping("/nearest")
    public List<PlaceDistanceDto> nearest(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam Category category,
            @RequestParam(defaultValue = "50") @Min(1) @Max(200) int limit
    ) {
        return service.nearest(lat, lng, category, limit);
    }

}
