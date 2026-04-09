package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.CoTesto;
import com.survey.repo.CoTestoRepository;

@Service
public class CoTestoService {

    @Autowired
    private CoTestoRepository coTestoRepository;

    // Get filtered data based on provided parameters
    public List<CoTesto> getFilteredCo(String region, String season, String category, String subCategory, String criteria) {
        if (category != null && subCategory != null && criteria != null) {
            return coTestoRepository.findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(region, season, category, subCategory, criteria);
        } else if (category != null && subCategory != null) {
            return coTestoRepository.findByRegionAndSeasonAndCategoryAndSubCategory(region, season, category, subCategory);
        } else if (category != null) {
            return coTestoRepository.findByRegionAndSeasonAndCategory(region, season, category);
        } else {
            return coTestoRepository.findByRegionAndSeason(region, season);
        }
    }

    // Get all CoTesto records
    public List<CoTesto> getAllCoData() {
        return coTestoRepository.findAll();
    }

    // Get distinct regions for filtering
    public List<String> getDistinctRegions() {
        return coTestoRepository.findDistinctRegions();
    }

    // Get distinct categories for filtering
    public List<String> getDistinctCategories() {
        return coTestoRepository.findDistinctCategories();
    }

    // Get distinct subcategories for filtering
    public List<String> getDistinctSubCategories() {
        return coTestoRepository.findDistinctSubCategories();
    }

    // Get distinct criteria for filtering
    public List<String> getDistinctCriteria() {
        return coTestoRepository.findDistinctCriteria();
    }

    // Get distinct seasons for filtering
    public List<String> getDistinctSeasons() {
        return coTestoRepository.findDistinctSeasons();
    }

    public List<Object[]> getParameterWiseData(String season) {
        return coTestoRepository.findParameterWiseData(season);
    }

    public List<Object[]> getLocationWiseData(String region, String season) {
        return coTestoRepository.findLocationWiseData(region, season);
    }

    public List<Object[]> getLandUseWiseData(String region, String season) {
        return coTestoRepository.findLandUseWiseData(region, season);
    }
}
