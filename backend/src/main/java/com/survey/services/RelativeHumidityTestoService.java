package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.RelativeHumidityTesto;
import com.survey.repo.RelativeHumidityTestoRepository;

@Service
public class RelativeHumidityTestoService {

    @Autowired
    private RelativeHumidityTestoRepository relativeHumidityTestoRepository;

    // Filtered data with subCategory support
    public List<RelativeHumidityTesto> getFilteredRelativeHumidity(String region, String season, String category, String subCategory, String criteria) {
        if (category != null && subCategory != null && criteria != null) {
            return relativeHumidityTestoRepository.findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(region, season, category, subCategory, criteria);
        } else if (category != null && subCategory != null) {
            return relativeHumidityTestoRepository.findByRegionAndSeasonAndCategoryAndSubCategory(region, season, category, subCategory);
        } else if (category != null) {
            return relativeHumidityTestoRepository.findByRegionAndSeasonAndCategory(region, season, category);
        } else {
            return relativeHumidityTestoRepository.findByRegionAndSeason(region, season);
        }
    }

    // Optional: remove this duplicate unless required separately
    public List<RelativeHumidityTesto> getFilteredHumidity(String region, String season, String category, String subCategory, String criteria) {
        return getFilteredRelativeHumidity(region, season, category, subCategory, criteria);
    }

    // All data
    public List<RelativeHumidityTesto> getAllHumidityData() {
        return relativeHumidityTestoRepository.findAll();
    }

    // Distinct filter values
    public List<String> getDistinctRegions() {
        return relativeHumidityTestoRepository.findDistinctRegions();
    }

    public List<String> getDistinctCategories() {
        return relativeHumidityTestoRepository.findDistinctCategories();
    }

    public List<String> getDistinctSubCategories() {
        return relativeHumidityTestoRepository.findDistinctSubCategories();
    }

    public List<String> getDistinctCriteria() {
        return relativeHumidityTestoRepository.findDistinctCriteria();
    }

    public List<String> getDistinctSeasons() {
        return relativeHumidityTestoRepository.findDistinctSeasons();
    }

    // Graph data
    public List<Object[]> getParameterWiseData(String region, String season) {
        return relativeHumidityTestoRepository.findParameterWiseData(region, season);
    }

    public List<Object[]> getLocationWiseData(String region, String season, String criteria, String category) {
        return relativeHumidityTestoRepository.findLocationWiseData(region, season, criteria, category);
    }

    public List<Object[]> getLandUseWiseData(String region, String season, String criteria, String category) {
        return relativeHumidityTestoRepository.findLandUseWiseData(region, season, criteria, category);
    }
}
