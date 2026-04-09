package com.survey.repo;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.survey.entity.Grimms;

public interface GrimmsRepository extends JpaRepository<Grimms, Long> {
    
    @Query("SELECT g FROM Grimms g WHERE g.region = ?1 AND g.season = ?2")
    List<Grimms> findByRegionAndSeason(String region, String season);
    
    @Query("SELECT g FROM Grimms g WHERE g.region = ?1 AND g.season = ?2 AND g.category = ?3")
    List<Grimms> findByRegionAndSeasonAndCategory(String region, String season, String category);
    
    @Query("SELECT g FROM Grimms g WHERE g.region = ?1 AND g.season = ?2 AND g.category = ?3 AND g.criteria = ?4")
    List<Grimms> findByRegionAndSeasonCategoryAndCriteria(String region, String season, String category, String criteria);
    
    @Query("SELECT DISTINCT g.category FROM Grimms g")
    List<String> findDistinctCategories();
    
    @Query("SELECT DISTINCT g.subCategory FROM Grimms g")
    List<String> findDistinctSubCategories();
    
    @Query("SELECT DISTINCT g.criteria FROM Grimms g")
    List<String> findDistinctCriteria();
    
    @Query("SELECT DISTINCT g.season FROM Grimms g")
    List<String> findDistinctSeasons();
    
    @Query("SELECT DISTINCT g.region FROM Grimms g")
    List<String> findDistinctRegions();
    
    // Fetching parameterwise data
    @Query("SELECT g.pm1, g.pm2_5, g.pm10 FROM Grimms g WHERE g.season = ?1")
    List<Object[]> findParameterWiseData(String season);
    
    // Fetching locationwise data
    @Query("SELECT g.locationId, g.pm1, g.pm2_5, g.pm10 FROM Grimms g WHERE g.region = ?1 AND g.season = ?2")
    List<Object[]> findLocationWiseData(String region, String season);
    
    // Fetching landusewise data
    @Query("SELECT g.criteria, g.pm1, g.pm2_5, g.pm10 FROM Grimms g WHERE g.region = ?1 AND g.season = ?2")
    List<Object[]> findLandUseWiseData(String region, String season);
    
    List<Grimms> findByRegionAndSeasonAndCategoryAndCriteria(String region, String season, String category, String criteria);
    
//    List<Grimms> findByRegionAndSeasonAndCategoryAndCriteria(String region, String season, String category, String criteria, Pageable pageable);

  

    List<Grimms> findByRegionAndSeasonAndCategoryAndSubCategory(String region, String season, String category, String subCategory);

    List<Grimms> findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(String region, String season, String category, String subCategory, String criteria);

    
}
