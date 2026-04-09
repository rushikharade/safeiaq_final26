package com.survey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.survey.entity.CoTesto;
import com.survey.services.CoTestoService;

@RestController
@RequestMapping("/api/co")
@CrossOrigin("*")

public class CoTestoController {

    @Autowired
    private CoTestoService coTestoService;

 // Endpoint to fetch filtered CoTesto data
    @GetMapping("/filter")
    public ResponseEntity<List<CoTesto>> getFilteredData(
        @RequestParam(required = false) String region,
        @RequestParam(required = false) String season,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String subCategory,
        @RequestParam(required = false) String criteria) {

        // ✅ Pass subCategory to the updated service method
        List<CoTesto> filteredData = coTestoService.getFilteredCo(region, season, category, subCategory, criteria);
        
        if (filteredData.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(filteredData);
    }


    // Endpoint to fetch all CoTesto data
    @GetMapping("/all")
    public ResponseEntity<List<CoTesto>> getAllData() {
        List<CoTesto> allData = coTestoService.getAllCoData();
        return ResponseEntity.ok(allData);
    }

    // Endpoint to get distinct regions
    @GetMapping("/regions")
    public ResponseEntity<List<String>> getDistinctRegions() {
        List<String> regions = coTestoService.getDistinctRegions();
        return ResponseEntity.ok(regions);
    }

    // Endpoint to get distinct categories
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getDistinctCategories() {
        List<String> categories = coTestoService.getDistinctCategories();
        return ResponseEntity.ok(categories);
    }

    // Endpoint to get distinct subcategories
    @GetMapping("/subcategories")
    public ResponseEntity<List<String>> getDistinctSubCategories() {
        List<String> subCategories = coTestoService.getDistinctSubCategories();
        return ResponseEntity.ok(subCategories);
    }

    // Endpoint to get distinct criteria
    @GetMapping("/criteria")
    public ResponseEntity<List<String>> getDistinctCriteria() {
        List<String> criteria = coTestoService.getDistinctCriteria();
        return ResponseEntity.ok(criteria);
    }

    // Endpoint to get distinct seasons
    @GetMapping("/seasons")
    public ResponseEntity<List<String>> getDistinctSeasons() {
        List<String> seasons = coTestoService.getDistinctSeasons();
        return ResponseEntity.ok(seasons);
    }
    
    @GetMapping("/parameterwise")
    public ResponseEntity<List<Object[]>> getParameterWiseData(
            @RequestParam String region,
            @RequestParam String season) {
            List<Object[]> data = coTestoService.getLocationWiseData(region, season);
            return ResponseEntity.ok(data);
    }

 
    @GetMapping("/locationwise")
    public ResponseEntity<List<Object[]>> getLocationWiseData(
        @RequestParam String region,
        @RequestParam String season) {
        List<Object[]> data = coTestoService.getLocationWiseData(region, season);
        return ResponseEntity.ok(data);
    }


    @GetMapping("/landusewise")
    public ResponseEntity<List<Object[]>> getLandUseWiseData(
        @RequestParam String region,
        @RequestParam String season) {
        List<Object[]> data = coTestoService.getLandUseWiseData(region, season);
        return ResponseEntity.ok(data);
    }
    

}
