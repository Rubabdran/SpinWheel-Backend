package com.example.nearestpicker.place;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;


public interface PlaceRepository extends JpaRepository<Place, Long> {


    // Call the SQL function created in pgAdmin: nearest_no_postgis(lat, lng, cat, limit)
    @Query(value = "SELECT * FROM nearest_no_postgis(:lat, :lng, CAST(:category AS category_enum), :limit)", nativeQuery = true)
    List<Object[]> callNearestFunction(@Param("lat") double lat,
                                       @Param("lng") double lng,
                                       @Param("category") String category,
                                       @Param("limit") int limit);
}