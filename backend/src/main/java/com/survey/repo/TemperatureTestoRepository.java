package com.survey.repo;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.survey.entity.TemperatureTesto;

@Repository
public interface TemperatureTestoRepository extends JpaRepository<TemperatureTesto, Long> {

    List<TemperatureTesto> findByRegionAndSeason(String region, String season);
    List<TemperatureTesto> findByRegionAndSeasonAndCategory(String region, String season, String category);
    List<TemperatureTesto> findByRegionAndSeasonAndCategoryAndCriteria(String region, String season, String category, String criteria);

    @Query("SELECT DISTINCT t.region FROM TemperatureTesto t")
    List<String> findDistinctRegions();

    @Query("SELECT DISTINCT t.category FROM TemperatureTesto t")
    List<String> findDistinctCategories();

    @Query("SELECT DISTINCT t.subCategory FROM TemperatureTesto t")
    List<String> findDistinctSubCategories();

    @Query("SELECT DISTINCT t.criteria FROM TemperatureTesto t")
    List<String> findDistinctCriteria();

    @Query("SELECT DISTINCT t.season FROM TemperatureTesto t")
    List<String> findDistinctSeasons();
    
    @Query("SELECT t FROM TemperatureTesto t WHERE t.region = ?1 AND t.season = ?2")
    List<Object[]> findParameterWiseData(String region, String season);

    @Query("SELECT t.temperature, t.locationId, t.dateTime FROM TemperatureTesto t WHERE t.region = ?1 AND t.season = ?2")
    List<Object[]> findLocationWiseData(String region, String season);

    @Query("SELECT t.temperature, t.locationId, t.dateTime FROM TemperatureTesto t WHERE t.region = ?1 AND t.season = ?2")
    List<Object[]> findLandUseWiseData(String region, String season);
    
    List<TemperatureTesto> findByRegionAndSeasonAndCategoryAndSubCategory(String region, String season, String category, String subCategory);

    List<TemperatureTesto> findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(String region, String season, String category, String subCategory, String criteria);
}
