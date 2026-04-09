package com.survey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.survey.entity.RelativeHumidityTesto;
import com.survey.services.RelativeHumidityTestoService;

@RestController
@RequestMapping("/api/humidity")
@CrossOrigin("*")

public class RelativeHumidityTestoController {

    @Autowired
    private RelativeHumidityTestoService relativeHumidityTestoService;

 // Endpoint to fetch filtered Relative Humidity data
    @GetMapping("/filter")
    public ResponseEntity<List<RelativeHumidityTesto>> getFilteredData(
        @RequestParam(required = false) String region,
        @RequestParam(required = false) String season,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String subCategory,
        @RequestParam(required = false) String criteria) {

        // ✅ Pass subCategory to the correct service method
        List<RelativeHumidityTesto> filteredData = relativeHumidityTestoService.getFilteredHumidity(
            region, season, category, subCategory, criteria);
        
        if (filteredData.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(filteredData);
    }


    // Endpoint to fetch all Relative Humidity data
    @GetMapping("/all")
    public ResponseEntity<List<RelativeHumidityTesto>> getAllData() {
        List<RelativeHumidityTesto> allData = relativeHumidityTestoService.getAllHumidityData();
        return ResponseEntity.ok(allData);
    }

    // Endpoint to get distinct regions
    @GetMapping("/regions")
    public ResponseEntity<List<String>> getDistinctRegions() {
        List<String> regions = relativeHumidityTestoService.getDistinctRegions();
        return ResponseEntity.ok(regions);
    }

    // Endpoint to get distinct categories
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getDistinctCategories() {
        List<String> categories = relativeHumidityTestoService.getDistinctCategories();
        return ResponseEntity.ok(categories);
    }

    // Endpoint to get distinct subcategories
    @GetMapping("/subcategories")
    public ResponseEntity<List<String>> getDistinctSubCategories() {
        List<String> subCategories = relativeHumidityTestoService.getDistinctSubCategories();
        return ResponseEntity.ok(subCategories);
    }

    // Endpoint to get distinct criteria
    @GetMapping("/criteria")
    public ResponseEntity<List<String>> getDistinctCriteria() {
        List<String> criteria = relativeHumidityTestoService.getDistinctCriteria();
        return ResponseEntity.ok(criteria);
    }

    // Endpoint to get distinct seasons
    @GetMapping("/seasons")
    public ResponseEntity<List<String>> getDistinctSeasons() {
        List<String> seasons = relativeHumidityTestoService.getDistinctSeasons();
        return ResponseEntity.ok(seasons);
    }
    
    @GetMapping("/parameterwise")
    public ResponseEntity<List<Object[]>> getParameterWiseData(
            @RequestParam String region,
            @RequestParam String season) {
        List<Object[]> data = relativeHumidityTestoService.getParameterWiseData(region, season);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/locationwise")
    public ResponseEntity<List<Object[]>> getLocationWiseData(@RequestParam String region, @RequestParam String season, @RequestParam String criteria, @RequestParam String category) {
        List<Object[]> data = relativeHumidityTestoService.getLocationWiseData(region, season, criteria, category);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/landusewise")
    public ResponseEntity<List<Object[]>> getLandUseWiseData(@RequestParam String region, @RequestParam String season, @RequestParam String criteria, @RequestParam String category) {
        List<Object[]> data = relativeHumidityTestoService.getLandUseWiseData(region, season, criteria, category);
        return ResponseEntity.ok(data);
    }
}
