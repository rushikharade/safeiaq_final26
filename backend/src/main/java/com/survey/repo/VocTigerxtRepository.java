package com.survey.repo;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.survey.entity.VocTigerxt;

@Repository
public interface VocTigerxtRepository extends JpaRepository<VocTigerxt, Long> {

    // Custom query to fetch parameter-wise data for region and season
    @Query("SELECT v.voc, v.locationId, v.dateTime FROM VocTigerxt v WHERE v.region = ?1 AND v.season = ?2")
    List<Object[]> findParameterWiseData(String region, String season);

    // Other query methods based on region, season, category, and criteria
    @Query("SELECT v.voc, v.locationId, v.dateTime FROM VocTigerxt v WHERE v.region = ?1 AND v.season = ?2 AND v.category = ?3 AND v.criteria = ?4")
    List<Object[]> findLocationWiseData(String region, String season, String category, String criteria);

    @Query("SELECT v.voc, v.locationId, v.dateTime FROM VocTigerxt v WHERE v.region = ?1 AND v.season = ?2 AND v.category = ?3 AND v.criteria = ?4")
    List<Object[]> findLandUseWiseData(String region, String season, String category, String criteria);

    // Method to retrieve filtered VOC data
    List<VocTigerxt> findByRegionAndSeason(String region, String season);
    List<VocTigerxt> findByRegionAndSeasonAndCategory(String region, String season, String category);
    List<VocTigerxt> findByRegionAndSeasonAndCategoryAndCriteria(String region, String season, String category, String criteria);

    // Methods to retrieve distinct values for filtering
    @Query("SELECT DISTINCT v.region FROM VocTigerxt v")
    List<String> findDistinctRegions();

    @Query("SELECT DISTINCT v.category FROM VocTigerxt v")
    List<String> findDistinctCategories();

    @Query("SELECT DISTINCT v.subCategory FROM VocTigerxt v")
    List<String> findDistinctSubCategories();

    @Query("SELECT DISTINCT v.criteria FROM VocTigerxt v")
    List<String> findDistinctCriteria();

    @Query("SELECT DISTINCT v.season FROM VocTigerxt v")
    List<String> findDistinctSeasons();
    
    List<VocTigerxt> findByRegionAndSeasonAndCategoryAndSubCategory(String region, String season, String category, String subCategory);

    List<VocTigerxt> findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(String region, String season, String category, String subCategory, String criteria);
}
