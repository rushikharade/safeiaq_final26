package com.survey.repo;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.survey.entity.RelativeHumidityTesto;

@Repository
public interface RelativeHumidityTestoRepository extends JpaRepository<RelativeHumidityTesto, Long> {

    List<RelativeHumidityTesto> findByRegionAndSeason(String region, String season);

    List<RelativeHumidityTesto> findByRegionAndSeasonAndCategory(String region, String season, String category);

    List<RelativeHumidityTesto> findByRegionAndSeasonAndCategoryAndCriteria(String region, String season, String category, String criteria);

    @Query("SELECT DISTINCT r.region FROM RelativeHumidityTesto r")
    List<String> findDistinctRegions();

    @Query("SELECT DISTINCT r.category FROM RelativeHumidityTesto r")
    List<String> findDistinctCategories();

    @Query("SELECT DISTINCT r.subCategory FROM RelativeHumidityTesto r")
    List<String> findDistinctSubCategories();

    @Query("SELECT DISTINCT r.criteria FROM RelativeHumidityTesto r")
    List<String> findDistinctCriteria();

    @Query("SELECT DISTINCT r.season FROM RelativeHumidityTesto r")
    List<String> findDistinctSeasons();
    
    @Query("SELECT r FROM FROM RelativeHumidityTesto r WHERE r.region = ?1 AND r.season = ?2")
    List<Object[]> findParameterWiseData(String region, String season);

    @Query("SELECT r.relativeHumidity, r.locationId, r.dateTime FROM RelativeHumidityTesto r WHERE r.region = ?1 AND r.season = ?2 AND r.criteria = ?3 AND r.category = ?4")
    List<Object[]> findLocationWiseData(String region, String season, String criteria, String category);

    @Query("SELECT r.relativeHumidity, r.locationId, r.dateTime FROM RelativeHumidityTesto r WHERE r.region = ?1 AND r.season = ?2 AND r.criteria = ?3 AND r.category = ?4")
    List<Object[]> findLandUseWiseData(String region, String season, String criteria, String category);
    
  
    List<RelativeHumidityTesto> findByRegionAndSeasonAndCategoryAndSubCategory(String region, String season, String category, String subCategory);

    List<RelativeHumidityTesto> findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(String region, String season, String category, String subCategory, String criteria);

}
