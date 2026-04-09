package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.Co2Testo;
import com.survey.repo.Co2TestoRepository;

@Service
public class Co2TestoService {

    @Autowired
    private Co2TestoRepository co2TestoRepository;

    // Get filtered data based on provided parameters including subCategory
    public List<Co2Testo> getFilteredCo2(String region, String season, String category, String subCategory, String criteria) {
        if (category != null && subCategory != null && criteria != null) {
            return co2TestoRepository.findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(region, season, category, subCategory, criteria);
        } else if (category != null && subCategory != null) {
            return co2TestoRepository.findByRegionAndSeasonAndCategoryAndSubCategory(region, season, category, subCategory);
        } else if (category != null) {
            return co2TestoRepository.findByRegionAndSeasonAndCategory(region, season, category);
        } else {
            return co2TestoRepository.findByRegionAndSeason(region, season);
        }
    }

    // Get all Co2Testo records
    public List<Co2Testo> getAllCo2Data() {
        return co2TestoRepository.findAll();
    }

    // Get distinct regions for filtering
    public List<String> getDistinctRegions() {
        return co2TestoRepository.findDistinctRegions();
    }

    // Get distinct categories for filtering
    public List<String> getDistinctCategories() {
        return co2TestoRepository.findDistinctCategories();
    }

    // Get distinct subcategories for filtering
    public List<String> getDistinctSubCategories() {
        return co2TestoRepository.findDistinctSubCategories();
    }

    // Get distinct criteria for filtering
    public List<String> getDistinctCriteria() {
        return co2TestoRepository.findDistinctCriteria();
    }

    // Get distinct seasons for filtering
    public List<String> getDistinctSeasons() {
        return co2TestoRepository.findDistinctSeasons();
    }

    public List<Object[]> getParameterWiseData(String season) {
        return co2TestoRepository.findParameterWiseData(season);
    }

    public List<Object[]> getLocationWiseData(String region, String season) {
        return co2TestoRepository.findLocationWiseData(region, season);
    }

    public List<Object[]> getLandUseWiseData(String region, String season) {
        return co2TestoRepository.findLandUseWiseData(region, season);
    }
}
