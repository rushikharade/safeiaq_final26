package com.survey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.survey.dto.AqiCaaqmsDataDTO;
import com.survey.services.AqiCaaqmsDataService;


@RestController
@CrossOrigin("*")
public class AqiCaaqmsDataController {
	
    @Autowired
    private AqiCaaqmsDataService aqiCaaqmsDataService;

    @GetMapping("/data")
    public List<AqiCaaqmsDataDTO> getAqiCaaqmsData(
            @RequestParam String region, 
            @RequestParam String season) {

        // Fetch data from service based on region and season
        return aqiCaaqmsDataService.getAqiCaaqmsDataByRegionAndSeason(region, season);
    }

}
