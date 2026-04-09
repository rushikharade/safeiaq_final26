package com.survey.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.AirQualityData;
import com.survey.repo.AirQualityDataRepository;

import java.util.List;

@Service
public class AirQualityDataService {

	@Autowired
    private final AirQualityDataRepository airQualityDataRepository;

    
    public AirQualityDataService(AirQualityDataRepository airQualityDataRepository) {
        this.airQualityDataRepository = airQualityDataRepository;
    }

    public List<AirQualityData> getAllAirQualityData() {
        return airQualityDataRepository.findAll();
    }

    public AirQualityData addAirQualityData(AirQualityData airQualityData) {
        return airQualityDataRepository.save(airQualityData);
    }
    
    public int getSchoolCount() {
        return airQualityDataRepository.countAll();
    }

    // Other CRUD methods can be added here as required
}

