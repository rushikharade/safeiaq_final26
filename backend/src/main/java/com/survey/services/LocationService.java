package com.survey.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.Location;
import com.survey.repo.LocationRepository;

import java.util.List;
import java.util.Map;
import java.util.HashMap;


@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    public List<Location> getLocationsByRegionSeasonAndStatus(String region, String season, String status) {
        return locationRepository.findByRegionSeasonAndStatus(region, season, status);
    }

    public List<Location> getAllCompletedLocations() {
        return locationRepository.findByStatus("Completed");
    }
    // Get completed locations for a given region and season
    public List<Location> getCompletedLocations(String region, String season) {
        return locationRepository.findByRegionAndSeasonAndStatus(region, season, "Completed");
    }

    // Get ongoing locations for a given region and season
    public List<Location> getOngoingLocations(String region, String season) {
        return locationRepository.findByRegionAndSeasonAndStatus(region, season, "Ongoing");
    }
    
    public List<Location> getLocationsByRegionAndSeason(String region, String season) {
        return locationRepository.findByRegionAndSeason(region, season);
    }
    
    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }
    
    // Method to get the count of completed locations by category
    public Long getCountOfCompletedLocationsByCategory(String category) {
        return locationRepository.countCompletedLocationsByCategory(category);
    }
    
    public Map<String, Long> getCompletedLocationsCountByCategory() {
        List<Object[]> result = locationRepository.countCompletedLocationsByCategory();
        
        // Log the raw result for debugging
        for (Object[] row : result) {
            String category = (String) row[0];
            Long count = (Long) row[1];
            System.out.println("Category: " + category + ", Count: " + count);
        }
        
        // Transform the result into a Map<Category, Count>
        Map<String, Long> categoryCountMap = new HashMap<>();
        for (Object[] row : result) {
            String category = (String) row[0];
            Long count = (Long) row[1];
            categoryCountMap.put(category, count);
        }
        
        return categoryCountMap;
    }
    
    public List<Location> getCompletedLocationsByRegion(String region) {
        return locationRepository.findByRegionAndStatus(region, "completed");
    }

}

