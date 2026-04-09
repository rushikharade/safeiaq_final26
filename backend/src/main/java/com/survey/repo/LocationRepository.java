package com.survey.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.survey.entity.Location;

import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Long> {

    // Query to filter locations by region, season, and status
    @Query("SELECT l FROM Location l WHERE l.region = :region AND l.season = :season AND l.status = :status")
    List<Location> findByRegionSeasonAndStatus(String region, String season, String status);

    // Query to find all completed locations with Google Map link
    @Query("SELECT l FROM Location l WHERE l.status = 'completed' AND l.googleMapLink IS NOT NULL")
    List<Location> findAllCompletedLocations();
    
    List<Location> findByRegionAndSeasonAndStatus(String region, String season, String status);
    
    List<Location> findByRegionAndSeason(String region, String season);
    
    List<Location> findByStatus(String status);
    
    @Query("SELECT COUNT(l) FROM Location l WHERE l.status = 'Completed' AND l.category = :category")
    Long countCompletedLocationsByCategory(String category);
    
    @Query("SELECT COALESCE(l.category, 'Uncategorized'), COUNT(l) FROM Location l WHERE LOWER(l.status) = 'completed' GROUP BY l.category")
    List<Object[]> countCompletedLocationsByCategory();
    
    List<Location> findByRegionAndStatus(String region, String status);




}

