package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.WindVelocityTesto;
import com.survey.repo.WindVelocityTestoRepository;

@Service
public class WindVelocityTestoService {

    @Autowired
    private WindVelocityTestoRepository windVelocityTestoRepository;

    // Get filtered data including subCategory
    public List<WindVelocityTesto> getFilteredWindVelocity(String region, String season, String category, String subCategory, String criteria) {
        if (category != null && subCategory != null && criteria != null) {
            return windVelocityTestoRepository.findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(region, season, category, subCategory, criteria);
        } else if (category != null && subCategory != null) {
            return windVelocityTestoRepository.findByRegionAndSeasonAndCategoryAndSubCategory(region, season, category, subCategory);
        } else if (category != null) {
            return windVelocityTestoRepository.findByRegionAndSeasonAndCategory(region, season, category);
        } else {
            return windVelocityTestoRepository.findByRegionAndSeason(region, season);
        }
    }

    // Get all Wind Velocity data
    public List<WindVelocityTesto> getAllWindVelocityData() {
        return windVelocityTestoRepository.findAll();
    }

    // Distinct filter values
    public List<String> getDistinctRegions() {
        return windVelocityTestoRepository.findDistinctRegions();
    }

    public List<String> getDistinctCategories() {
        return windVelocityTestoRepository.findDistinctCategories();
    }

    public List<String> getDistinctSubCategories() {
        return windVelocityTestoRepository.findDistinctSubCategories();
    }

    public List<String> getDistinctCriteria() {
        return windVelocityTestoRepository.findDistinctCriteria();
    }

    public List<String> getDistinctSeasons() {
        return windVelocityTestoRepository.findDistinctSeasons();
    }

    // Graph-related data
    public List<Object[]> getParameterWiseData(String region, String season) {
        return windVelocityTestoRepository.findParameterWiseData(region, season);
    }

    public List<Object[]> getLocationWiseData(String region, String season, String criteria, String category) {
        return windVelocityTestoRepository.findLocationWiseData(region, season, criteria, category);
    }

    public List<Object[]> getLandUseWiseData(String region, String season, String criteria, String category) {
        return windVelocityTestoRepository.findLandUseWiseData(region, season, criteria, category);
    }
}
