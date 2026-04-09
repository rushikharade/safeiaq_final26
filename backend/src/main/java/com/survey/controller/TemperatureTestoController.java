package com.survey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.survey.entity.TemperatureTesto;
import com.survey.services.TemperatureTestoService;

@RestController
@RequestMapping("/api/temperature")
@CrossOrigin("*")

public class TemperatureTestoController {

    @Autowired
    private TemperatureTestoService temperatureTestoService;

    // Endpoint to fetch filtered temperature data


    // Endpoint to fetch all temperature data
    @GetMapping("/all")
    public ResponseEntity<List<TemperatureTesto>> getAllData() {
        List<TemperatureTesto> allData = temperatureTestoService.getAllTemperatureData();
        return ResponseEntity.ok(allData);
    }

    // Endpoint to get distinct regions
    @GetMapping("/regions")
    public ResponseEntity<List<String>> getDistinctRegions() {
        List<String> regions = temperatureTestoService.getDistinctRegions();
        return ResponseEntity.ok(regions);
    }

    // Endpoint to get distinct categories
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getDistinctCategories() {
        List<String> categories = temperatureTestoService.getDistinctCategories();
        return ResponseEntity.ok(categories);
    }

    // Endpoint to get distinct subcategories
    @GetMapping("/subcategories")
    public ResponseEntity<List<String>> getDistinctSubCategories() {
        List<String> subCategories = temperatureTestoService.getDistinctSubCategories();
        return ResponseEntity.ok(subCategories);
    }

    // Endpoint to get distinct criteria
    @GetMapping("/criteria")
    public ResponseEntity<List<String>> getDistinctCriteria() {
        List<String> criteria = temperatureTestoService.getDistinctCriteria();
        return ResponseEntity.ok(criteria);
    }

    // Endpoint to get distinct seasons
    @GetMapping("/seasons")
    public ResponseEntity<List<String>> getDistinctSeasons() {
        List<String> seasons = temperatureTestoService.getDistinctSeasons();
        return ResponseEntity.ok(seasons);
    }
    

    @GetMapping("/parameterwise")
    public ResponseEntity<List<Object[]>> getParameterWiseData(
            @RequestParam String region,
            @RequestParam String season) {
        List<Object[]> data = temperatureTestoService.getParameterWiseData(region, season);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/locationwise")
    public ResponseEntity<List<Object[]>> getLocationWiseData(
            @RequestParam String region,
            @RequestParam String season,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String criteria) {
        List<Object[]> data = temperatureTestoService.getLocationWiseData(region, season, category, criteria);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/landusewise")
    public ResponseEntity<List<Object[]>> getLandUseWiseData(
            @RequestParam String region,
            @RequestParam String season,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String criteria) {
        List<Object[]> data = temperatureTestoService.getLandUseWiseData(region, season, category, criteria);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<TemperatureTesto>> getFilteredData(
            @RequestParam(required = false) String region,
            @RequestParam(required = false) String season,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String subCategory,
            @RequestParam(required = false) String criteria) {

        List<TemperatureTesto> filteredData = temperatureTestoService.getFilteredData(region, season, category, subCategory, criteria);
        
        if (filteredData.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(filteredData);
    }

}
