package com.survey.repo;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.survey.entity.CoTesto;

@Repository
public interface CoTestoRepository extends JpaRepository<CoTesto, Long> {

    List<CoTesto> findByRegionAndSeason(String region, String season);

    List<CoTesto> findByRegionAndSeasonAndCategory(String region, String season, String category);

    List<CoTesto> findByRegionAndSeasonAndCategoryAndCriteria(String region, String season, String category, String criteria);

    @Query("SELECT DISTINCT c.region FROM CoTesto c")
    List<String> findDistinctRegions();

    @Query("SELECT DISTINCT c.category FROM CoTesto c")
    List<String> findDistinctCategories();

    @Query("SELECT DISTINCT c.subCategory FROM CoTesto c")
    List<String> findDistinctSubCategories();

    @Query("SELECT DISTINCT c.criteria FROM CoTesto c")
    List<String> findDistinctCriteria();

    @Query("SELECT DISTINCT c.season FROM CoTesto c")
    List<String> findDistinctSeasons();
    
    @Query("SELECT c.co, c.locationId, c.dateTime FROM CoTesto c WHERE c.season = ?1 AND c.criteria = ?2 AND c.category = ?3")
    List<Object[]> findParameterWiseData(String season, String criteria, String category);

    @Query("SELECT c.co, c.locationId, c.dateTime FROM CoTesto c WHERE c.region = ?1 AND c.season = ?2 AND c.criteria = ?3 AND c.category = ?4")
    List<Object[]> findLocationWiseData(String region, String season, String criteria, String category);

    @Query("SELECT c.co, c.locationId, c.dateTime FROM CoTesto c WHERE c.region = ?1 AND c.season = ?2 AND c.criteria = ?3 AND c.category = ?4")
    List<Object[]> findLandUseWiseData(String region, String season, String criteria, String category);
    
    @Query("SELECT c.co, c.locationId, c.dateTime FROM CoTesto c WHERE c.season = ?1")
    List<Object[]> findParameterWiseData(String season);

    @Query("SELECT c.co, c.locationId, c.dateTime FROM CoTesto c WHERE c.region = ?1 AND c.season = ?2")
    List<Object[]> findLocationWiseData(String region, String season);

    @Query("SELECT c.co, c.locationId, c.dateTime FROM CoTesto c WHERE c.region = ?1 AND c.season = ?2")
    List<Object[]> findLandUseWiseData(String region, String season);
    

    List<CoTesto> findByRegionAndSeasonAndCategoryAndSubCategory(String region, String season, String category, String subCategory);

    List<CoTesto> findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(String region, String season, String category, String subCategory, String criteria);

}


