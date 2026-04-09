package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.Grimms;
import com.survey.repo.GrimmsRepository;

@Service
public class GrimmsService {

    @Autowired
    private GrimmsRepository grimmsRepository;

    public List<Grimms> getFilteredGrimms(String region, String season, String category, String subCategory, String criteria) {
        if (category != null && subCategory != null && criteria != null) {
            return grimmsRepository.findByRegionAndSeasonAndCategoryAndSubCategoryAndCriteria(region, season, category, subCategory, criteria);
        } else if (category != null && subCategory != null) {
            return grimmsRepository.findByRegionAndSeasonAndCategoryAndSubCategory(region, season, category, subCategory);
        } else if (category != null) {
            return grimmsRepository.findByRegionAndSeasonAndCategory(region, season, category);
        } else {
            return grimmsRepository.findByRegionAndSeason(region, season);
        }
    }

    public List<String> getDistinctCategories() {
        return grimmsRepository.findDistinctCategories();
    }

    public List<String> getDistinctSubCategories() {
        return grimmsRepository.findDistinctSubCategories();
    }

    public List<String> getDistinctCriteria() {
        return grimmsRepository.findDistinctCriteria();
    }

    public List<String> getDistinctSeasons() {
        return grimmsRepository.findDistinctSeasons();
    }

    public List<String> getDistinctRegions() {
        return grimmsRepository.findDistinctRegions();
    }

    public List<Object[]> getParameterWiseData(String season) {
        return grimmsRepository.findParameterWiseData(season);
    }

    public List<Object[]> getLocationWiseData(String region, String season) {
        return grimmsRepository.findLocationWiseData(region, season);
    }

    public List<Object[]> getLandUseWiseData(String region, String season) {
        return grimmsRepository.findLandUseWiseData(region, season);
    }
}
