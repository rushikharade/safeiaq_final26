package com.survey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.survey.entity.Co2Testo;
import com.survey.services.Co2TestoService;

@RestController
@RequestMapping("/api/co2")
@CrossOrigin("*")

public class Co2TestoController {

    @Autowired
    private Co2TestoService co2TestoService;

    @GetMapping("/parameterwise")
    public ResponseEntity<List<Object[]>> getParameterWiseData(
            @RequestParam String region,
            @RequestParam String season) {
            List<Object[]> data = co2TestoService.getLocationWiseData(region, season);
            return ResponseEntity.ok(data);
    }

 
    @GetMapping("/locationwise")
    public ResponseEntity<List<Object[]>> getLocationWiseData(
        @RequestParam String region,
        @RequestParam String season) {
        List<Object[]> data = co2TestoService.getLocationWiseData(region, season);
        return ResponseEntity.ok(data);
    }


    @GetMapping("/landusewise")
    public ResponseEntity<List<Object[]>> getLandUseWiseData(
        @RequestParam String region,
        @RequestParam String season) {
        List<Object[]> data = co2TestoService.getLandUseWiseData(region, season);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/filter")
    public ResponseEntity<List<Co2Testo>> getFilteredData(
        @RequestParam(required = false) String region,
        @RequestParam(required = false) String season,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String subCategory,  // ✅ Add this line
        @RequestParam(required = false) String criteria) {

        // ✅ Pass subCategory into the updated service method
        List<Co2Testo> filteredData = co2TestoService.getFilteredCo2(region, season, category, subCategory, criteria);

        if (filteredData.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(filteredData);
    }


    // Endpoint to fetch all Co2Testo data
    @GetMapping("/all")
    public ResponseEntity<List<Co2Testo>> getAllData() {
        List<Co2Testo> allData = co2TestoService.getAllCo2Data();
        return ResponseEntity.ok(allData);
    }

    // Endpoint to get distinct regions
    @GetMapping("/regions")
    public ResponseEntity<List<String>> getDistinctRegions() {
        List<String> regions = co2TestoService.getDistinctRegions();
        return ResponseEntity.ok(regions);
    }

    // Endpoint to get distinct categories
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getDistinctCategories() {
        List<String> categories = co2TestoService.getDistinctCategories();
        return ResponseEntity.ok(categories);
    }

    // Endpoint to get distinct subcategories
    @GetMapping("/subcategories")
    public ResponseEntity<List<String>> getDistinctSubCategories() {
        List<String> subCategories = co2TestoService.getDistinctSubCategories();
        return ResponseEntity.ok(subCategories);
    }

    // Endpoint to get distinct criteria
    @GetMapping("/criteria")
    public ResponseEntity<List<String>> getDistinctCriteria() {
        List<String> criteria = co2TestoService.getDistinctCriteria();
        return ResponseEntity.ok(criteria);
    }

    // Endpoint to get distinct seasons
    @GetMapping("/seasons")
    public ResponseEntity<List<String>> getDistinctSeasons() {
        List<String> seasons = co2TestoService.getDistinctSeasons();
        return ResponseEntity.ok(seasons);
    }
}
