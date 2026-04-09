package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.VocTigerxt;
import com.survey.repo.VocTigerxtRepository;

@Service
public class VocTigerxtService {

    @Autowired
    private VocTigerxtRepository vocTigerxtRepository;

    // Get filtered VOC data including subCategory
    public List<VocTigerxt> getFilteredVoc(String region, String season, String category, String subCategory, String criteria) {
        if (category != null && subCategory != null && criteria != null) {
            return vocTigerxtRepository.findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(region, season, category, subCategory, criteria);
        } else if (category != null && subCategory != null) {
            return vocTigerxtRepository.findByRegionAndSeasonAndCategoryAndSubCategory(region, season, category, subCategory);
        } else if (category != null) {
            return vocTigerxtRepository.findByRegionAndSeasonAndCategory(region, season, category);
        } else {
            return vocTigerxtRepository.findByRegionAndSeason(region, season);
        }
    }

    // Get all VOC records
    public List<VocTigerxt> getAllVocData() {
        return vocTigerxtRepository.findAll();
    }

    // Distinct filter values
    public List<String> getDistinctRegions() {
        return vocTigerxtRepository.findDistinctRegions();
    }

    public List<String> getDistinctCategories() {
        return vocTigerxtRepository.findDistinctCategories();
    }

    public List<String> getDistinctSubCategories() {
        return vocTigerxtRepository.findDistinctSubCategories();
    }

    public List<String> getDistinctCriteria() {
        return vocTigerxtRepository.findDistinctCriteria();
    }

    public List<String> getDistinctSeasons() {
        return vocTigerxtRepository.findDistinctSeasons();
    }

    // Graph data
    public List<Object[]> getParameterWiseData(String region, String season) {
        return vocTigerxtRepository.findParameterWiseData(region, season);
    }

    public List<Object[]> getLocationWiseData(String region, String season, String category, String criteria) {
        return vocTigerxtRepository.findLocationWiseData(region, season, category, criteria);
    }

    public List<Object[]> getLandUseWiseData(String region, String season, String category, String criteria) {
        return vocTigerxtRepository.findLandUseWiseData(region, season, category, criteria);
    }
}
