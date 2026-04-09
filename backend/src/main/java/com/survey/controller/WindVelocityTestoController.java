package com.survey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.survey.entity.WindVelocityTesto;
import com.survey.services.WindVelocityTestoService;

@RestController
@RequestMapping("/api/wind-velocity")
@CrossOrigin("*")

public class WindVelocityTestoController {

    @Autowired
    private WindVelocityTestoService windVelocityTestoService;

    @GetMapping("/filter")
    public ResponseEntity<List<WindVelocityTesto>> getFilteredData(
        @RequestParam(required = false) String region,
        @RequestParam(required = false) String season,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String subCategory,
        @RequestParam(required = false) String criteria) {

        List<WindVelocityTesto> filteredData = windVelocityTestoService.getFilteredWindVelocity(region, season, category, subCategory, criteria);

        if (filteredData.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(filteredData);
    }


    @GetMapping("/all")
    public ResponseEntity<List<WindVelocityTesto>> getAllData() {
        List<WindVelocityTesto> allData = windVelocityTestoService.getAllWindVelocityData();
        return ResponseEntity.ok(allData);
    }

    @GetMapping("/regions")
    public ResponseEntity<List<String>> getDistinctRegions() {
        List<String> regions = windVelocityTestoService.getDistinctRegions();
        return ResponseEntity.ok(regions);
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getDistinctCategories() {
        List<String> categories = windVelocityTestoService.getDistinctCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/subcategories")
    public ResponseEntity<List<String>> getDistinctSubCategories() {
        List<String> subCategories = windVelocityTestoService.getDistinctSubCategories();
        return ResponseEntity.ok(subCategories);
    }

    @GetMapping("/criteria")
    public ResponseEntity<List<String>> getDistinctCriteria() {
        List<String> criteria = windVelocityTestoService.getDistinctCriteria();
        return ResponseEntity.ok(criteria);
    }

    @GetMapping("/seasons")
    public ResponseEntity<List<String>> getDistinctSeasons() {
        List<String> seasons = windVelocityTestoService.getDistinctSeasons();
        return ResponseEntity.ok(seasons);
    }
    @GetMapping("/parameterwise")
    public ResponseEntity<List<Object[]>> getParameterWiseData(
            @RequestParam String region,
            @RequestParam String season) {
        List<Object[]> data = windVelocityTestoService.getParameterWiseData(region, season);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/locationwise")
    public ResponseEntity<List<Object[]>> getLocationWiseData(@RequestParam String region, @RequestParam String season, @RequestParam String criteria, @RequestParam String category) {
        List<Object[]> data = windVelocityTestoService.getLocationWiseData(region, season, criteria, category);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/landusewise")
    public ResponseEntity<List<Object[]>> getLandUseWiseData(@RequestParam String region, @RequestParam String season, @RequestParam String criteria, @RequestParam String category) {
        List<Object[]> data = windVelocityTestoService.getLandUseWiseData(region, season, criteria, category);
        return ResponseEntity.ok(data);
    }
}
