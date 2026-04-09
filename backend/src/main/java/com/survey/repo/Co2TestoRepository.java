package com.survey.repo;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.survey.entity.Co2Testo;

@Repository
public interface Co2TestoRepository extends JpaRepository<Co2Testo, Long> {

    List<Co2Testo> findByRegionAndSeason(String region, String season);

    List<Co2Testo> findByRegionAndSeasonAndCategory(String region, String season, String category);

    List<Co2Testo> findByRegionAndSeasonAndCategoryAndCriteria(String region, String season, String category, String criteria);

    @Query("SELECT DISTINCT c.region FROM Co2Testo c")
    List<String> findDistinctRegions();

    @Query("SELECT DISTINCT c.category FROM Co2Testo c")
    List<String> findDistinctCategories();

    @Query("SELECT DISTINCT c.subCategory FROM Co2Testo c")
    List<String> findDistinctSubCategories();

    @Query("SELECT DISTINCT c.season FROM Co2Testo c")
    List<String> findDistinctSeasons();
    
    @Query("SELECT c.co2, c.locationId, c.dateTime FROM Co2Testo c WHERE c.season = ?1")
    List<Object[]> findParameterWiseData(String season);

    @Query("SELECT c.co2, c.locationId, c.dateTime FROM Co2Testo c WHERE c.region = ?1 AND c.season = ?2")
    List<Object[]> findLocationWiseData(String region, String season);

    @Query("SELECT c.co2, c.locationId, c.dateTime FROM Co2Testo c WHERE c.region = ?1 AND c.season = ?2")
    List<Object[]> findLandUseWiseData(String region, String season);
    

//    List<String> findDistinctCategoriesByRegionAndSeason(String region, String season);
    
    @Query("SELECT DISTINCT c.category FROM Co2Testo c WHERE c.region = ?1 AND c.season = ?2")
    List<String> findDistinctCategoriesByRegionAndSeason(String region, String season);
    
    // Find distinct locations
    @Query("SELECT DISTINCT c.locationId FROM Co2Testo c")
    List<String> findDistinctLocations();

    // Find distinct land-use criteria
    @Query("SELECT DISTINCT c.criteria FROM Co2Testo c")
    List<String> findDistinctCriteria();
    


    List<Co2Testo> findByRegionAndSeasonAndCategoryAndSubCategory(String region, String season, String category, String subCategory);

    List<Co2Testo> findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(String region, String season, String category, String subCategory, String criteria);
}
