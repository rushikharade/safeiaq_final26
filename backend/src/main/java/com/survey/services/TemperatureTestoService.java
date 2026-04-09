package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.TemperatureTesto;
import com.survey.repo.TemperatureTestoRepository;

@Service
public class TemperatureTestoService {

    @Autowired
    private TemperatureTestoRepository temperatureTestoRepository;

    // Get filtered temperature data with subCategory support
    public List<TemperatureTesto> getFilteredTemperature(String region, String season, String category, String subCategory, String criteria) {
        if (category != null && subCategory != null && criteria != null) {
            return temperatureTestoRepository.findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(region, season, category, subCategory, criteria);
        } else if (category != null && subCategory != null) {
            return temperatureTestoRepository.findByRegionAndSeasonAndCategoryAndSubCategory(region, season, category, subCategory);
        } else if (category != null) {
            return temperatureTestoRepository.findByRegionAndSeasonAndCategory(region, season, category);
        } else {
            return temperatureTestoRepository.findByRegionAndSeason(region, season);
        }
    }

    // Optional: retained for compatibility; could be deprecated
    public List<TemperatureTesto> getFilteredData(String region, String season, String category, String subCategory, String criteria) {
        return getFilteredTemperature(region, season, category, subCategory, criteria);
    }

    // Get all temperature data
    public List<TemperatureTesto> getAllTemperatureData() {
        return temperatureTestoRepository.findAll();
    }

    // Get distinct values for filters
    public List<String> getDistinctRegions() {
        return temperatureTestoRepository.findDistinctRegions();
    }

    public List<String> getDistinctCategories() {
        return temperatureTestoRepository.findDistinctCategories();
    }

    public List<String> getDistinctSubCategories() {
        return temperatureTestoRepository.findDistinctSubCategories();
    }

    public List<String> getDistinctCriteria() {
        return temperatureTestoRepository.findDistinctCriteria();
    }

    public List<String> getDistinctSeasons() {
        return temperatureTestoRepository.findDistinctSeasons();
    }

    // Data for visualizations
    public List<Object[]> getParameterWiseData(String region, String season) {
        return temperatureTestoRepository.findParameterWiseData(region, season);
    }

    public List<Object[]> getLocationWiseData(String region, String season, String category, String criteria) {
        return temperatureTestoRepository.findLocationWiseData(region, season);
    }

    public List<Object[]> getLandUseWiseData(String region, String season, String category, String criteria) {
        return temperatureTestoRepository.findLandUseWiseData(region, season);
    }
}
