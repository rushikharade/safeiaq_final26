package com.survey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.survey.entity.VocTigerxt;
import com.survey.services.VocTigerxtService;

@RestController
@RequestMapping("/api/vocTigerxt")
@CrossOrigin("*")

public class VocTigerxtController {

    @Autowired
    private VocTigerxtService vocTigerxtService;

    // Endpoint for parameter-wise data (based on region and season)
    @GetMapping("/parameterwise")
    public ResponseEntity<List<Object[]>> getParameterWiseData(
            @RequestParam String region,
            @RequestParam String season) {
        List<Object[]> data = vocTigerxtService.getParameterWiseData(region, season);
        return ResponseEntity.ok(data);
    }

    // Endpoint for location-wise data (with category and criteria filters)
    @GetMapping("/locationwise")
    public ResponseEntity<List<Object[]>> getLocationWiseData(
        @RequestParam String region,
        @RequestParam String season,
        @RequestParam String category,
        @RequestParam String criteria) {
        List<Object[]> data = vocTigerxtService.getLocationWiseData(region, season, category, criteria);
        return ResponseEntity.ok(data);
    }

    // Endpoint for land-use-wise data (with category and criteria filters)
    @GetMapping("/landusewise")
    public ResponseEntity<List<Object[]>> getLandUseWiseData(
        @RequestParam String region,
        @RequestParam String season,
        @RequestParam String category,
        @RequestParam String criteria) {
        List<Object[]> data = vocTigerxtService.getLandUseWiseData(region, season, category, criteria);
        return ResponseEntity.ok(data);
    }

 // Endpoint for filtered VOC data
    @GetMapping("/filter")
    public ResponseEntity<List<VocTigerxt>> getFilteredData(
        @RequestParam(required = false) String region,
        @RequestParam(required = false) String season,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String subCategory,
        @RequestParam(required = false) String criteria) {

        List<VocTigerxt> filteredData = vocTigerxtService.getFilteredVoc(region, season, category, subCategory, criteria);

        if (filteredData.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(filteredData);
    }


    // Endpoint to fetch all VocTigerxt data
    @GetMapping("/all")
    public ResponseEntity<List<VocTigerxt>> getAllData() {
        List<VocTigerxt> allData = vocTigerxtService.getAllVocData();
        return ResponseEntity.ok(allData);
    }

    // Endpoint to get distinct regions
    @GetMapping("/regions")
    public ResponseEntity<List<String>> getDistinctRegions() {
        List<String> regions = vocTigerxtService.getDistinctRegions();
        return ResponseEntity.ok(regions);
    }

    // Endpoint to get distinct categories
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getDistinctCategories() {
        List<String> categories = vocTigerxtService.getDistinctCategories();
        return ResponseEntity.ok(categories);
    }

    // Endpoint to get distinct subcategories
    @GetMapping("/subcategories")
    public ResponseEntity<List<String>> getDistinctSubCategories() {
        List<String> subCategories = vocTigerxtService.getDistinctSubCategories();
        return ResponseEntity.ok(subCategories);
    }

    // Endpoint to get distinct criteria
    @GetMapping("/criteria")
    public ResponseEntity<List<String>> getDistinctCriteria() {
        List<String> criteria = vocTigerxtService.getDistinctCriteria();
        return ResponseEntity.ok(criteria);
    }

    // Endpoint to get distinct seasons
    @GetMapping("/seasons")
    public ResponseEntity<List<String>> getDistinctSeasons() {
        List<String> seasons = vocTigerxtService.getDistinctSeasons();
        return ResponseEntity.ok(seasons);
    }
}
