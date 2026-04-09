
package com.survey.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.survey.entity.AirQualityData;
import com.survey.services.AirQualityDataService;

import java.util.List;

@RestController
@RequestMapping("/school/air-quality-data")
@CrossOrigin("*")
public class AirQualityDataController {

	@Autowired
    private AirQualityDataService airQualityDataService;

    
//    public AirQualityDataController(AirQualityDataService airQualityDataService) {
//        this.airQualityDataService = airQualityDataService;
//    }

    @GetMapping("/all")
    public List<AirQualityData> getAllAirQualityData() {
        return airQualityDataService.getAllAirQualityData();
    }

    @PostMapping("/add")
    public AirQualityData addAirQualityData(@RequestBody AirQualityData airQualityData) {
        return airQualityDataService.addAirQualityData(airQualityData);
    }
    @GetMapping("/count")
    public ResponseEntity<Integer> getSchoolCount() {
        int schoolCount = airQualityDataService.getSchoolCount();
        return new ResponseEntity<>(schoolCount, HttpStatus.OK);
    }

    // Other CRUD endpoints can be added here as required
}

