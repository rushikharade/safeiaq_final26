package com.survey.repo;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.survey.entity.WindVelocityTesto;

@Repository
public interface WindVelocityTestoRepository extends JpaRepository<WindVelocityTesto, Long> {

    List<WindVelocityTesto> findByRegionAndSeason(String region, String season);

    List<WindVelocityTesto> findByRegionAndSeasonAndCategory(String region, String season, String category);

    List<WindVelocityTesto> findByRegionAndSeasonAndCategoryAndCriteria(String region, String season, String category, String criteria);

    @Query("SELECT DISTINCT w.region FROM WindVelocityTesto w")
    List<String> findDistinctRegions();

    @Query("SELECT DISTINCT w.category FROM WindVelocityTesto w")
    List<String> findDistinctCategories();

    @Query("SELECT DISTINCT w.subCategory FROM WindVelocityTesto w")
    List<String> findDistinctSubCategories();

    @Query("SELECT DISTINCT w.criteria FROM WindVelocityTesto w")
    List<String> findDistinctCriteria();

    @Query("SELECT DISTINCT w.season FROM WindVelocityTesto w")
    List<String> findDistinctSeasons();
    
    @Query("SELECT w FROM WindVelocityTesto w WHERE w.region = ?1 AND w.season = ?2")
    List<Object[]> findParameterWiseData(String region, String season);

    @Query("SELECT w.windVelocity, w.locationId, w.dateTime FROM WindVelocityTesto w WHERE w.region = ?1 AND w.season = ?2 AND w.criteria = ?3 AND w.category = ?4")
    List<Object[]> findLocationWiseData(String region, String season, String criteria, String category);

    @Query("SELECT w.windVelocity, w.locationId, w.dateTime FROM WindVelocityTesto w WHERE w.region = ?1 AND w.season = ?2 AND w.criteria = ?3 AND w.category = ?4")
    List<Object[]> findLandUseWiseData(String region, String season, String criteria, String category);
    
    List<WindVelocityTesto> findByRegionAndSeasonAndCategoryAndSubCategory(String region, String season, String category, String subCategory);

    List<WindVelocityTesto> findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(String region, String season, String category, String subCategory, String criteria);

}
