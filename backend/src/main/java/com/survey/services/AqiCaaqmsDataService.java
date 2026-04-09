package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.dto.AqiCaaqmsDataDTO;
import com.survey.repo.AqiCaaqmsDataRepository;

@Service
public class AqiCaaqmsDataService {

    @Autowired
    private AqiCaaqmsDataRepository aqiCaaqmsDataRepository;

    // Method to get data based on region and season
    public List<AqiCaaqmsDataDTO> getAqiCaaqmsDataByRegionAndSeason(String region, String season) {
        return aqiCaaqmsDataRepository.findDataByRegionAndSeason(region, season);
    }
}