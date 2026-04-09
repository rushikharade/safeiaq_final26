package com.survey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.survey.entity.Location;
import com.survey.services.LocationService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "*")  // Adjust this based on your frontend's URL
public class LocationController {

    @Autowired
    private LocationService locationService;

    // Endpoint to filter locations by region, season, and status
    @GetMapping("/filter")
    public List<Location> getLocationsByFilter(@RequestParam String region, 
                                               @RequestParam String season, 
                                               @RequestParam String status) {
        return locationService.getLocationsByRegionSeasonAndStatus(region, season, status);
    }
    
    @Autowired
    private LocationService locationService1;

    // Endpoint to get completed locations based on region and season
    @GetMapping("/completed")
    public List<Location> getCompletedLocations(
            @RequestParam String region,
            @RequestParam String season
    ) {
        return locationService.getCompletedLocations(region, season);
    }
    
    @GetMapping("/completed/all")
    public List<Location> getAllCompletedLocations() {
        return locationService.getAllCompletedLocations();
    }

    // Endpoint to get ongoing locations based on region and season
    @GetMapping("/ongoing")
    public List<Location> getOngoingLocations(
            @RequestParam String region,
            @RequestParam String season
    ) {
        return locationService.getOngoingLocations(region, season);
    }
    
    @GetMapping("/by-region-and-season")
    public List<Location> getLocationsByRegionAndSeason(
            @RequestParam String region,
            @RequestParam String season
    ) {
        return locationService.getLocationsByRegionAndSeason(region, season);
    }
    
    @GetMapping("/all")
    public List<Location> getAllLocations() {
        return locationService.getAllLocations();
    }
    
    @GetMapping("/completed/count")
    public Long getCountOfCompletedLocationsByCategory(@RequestParam String category) {
        return locationService.getCountOfCompletedLocationsByCategory(category);
    }
    
    @GetMapping("/completed/count-by-category")
    public Map<String, Long> getCompletedLocationsCountByCategory() {
        return locationService.getCompletedLocationsCountByCategory();
    }
    @GetMapping("/completed/by-region")
    public List<Location> getCompletedLocationsByRegion(@RequestParam String region) {
        return locationService.getCompletedLocationsByRegion(region);
    }

}


    


