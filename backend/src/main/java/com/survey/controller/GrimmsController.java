package com.survey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.survey.entity.Grimms;
import com.survey.services.GrimmsService;

@RestController
@RequestMapping("/api/grimms")
@CrossOrigin("*")

public class GrimmsController {

    @Autowired
    private GrimmsService grimmsService;

    @GetMapping("/filter")
    public ResponseEntity<List<Grimms>> getFilteredData(
        @RequestParam(required = false) String region,
        @RequestParam(required = false) String season,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String subCategory,
        @RequestParam(required = false) String criteria) {
        
        List<Grimms> filteredData = grimmsService.getFilteredGrimms(region, season, category, subCategory, criteria);
        return ResponseEntity.ok(filteredData);
    }


    @GetMapping("/categories")
    public List<String> getDistinctCategories() {
        return grimmsService.getDistinctCategories();
    }

    @GetMapping("/subcategories")
    public List<String> getDistinctSubCategories() {
        return grimmsService.getDistinctSubCategories();
    }

    @GetMapping("/criteria")
    public List<String> getDistinctCriteria() {
        return grimmsService.getDistinctCriteria();
    }

    @GetMapping("/seasons")
    public List<String> getDistinctSeasons() {
        return grimmsService.getDistinctSeasons();
    }

    @GetMapping("/regions")
    public List<String> getDistinctRegions() {
        return grimmsService.getDistinctRegions();
    }
    
    @GetMapping("/parameterwise")
    public ResponseEntity<List<Object[]>> getParameterWiseData(
            @RequestParam String region,
            @RequestParam String season) {
            List<Object[]> data = grimmsService.getLocationWiseData(region, season);
            return ResponseEntity.ok(data);
    }

    @GetMapping("/locationwise")
    public ResponseEntity<List<Object[]>> getLocationWiseData(
        @RequestParam String region,
        @RequestParam String season) {
        List<Object[]> data = grimmsService.getLocationWiseData(region, season);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/landusewise")
    public ResponseEntity<List<Object[]>> getLandUseWiseData(
        @RequestParam String region,
        @RequestParam String season) {
        List<Object[]> data = grimmsService.getLandUseWiseData(region, season);
        return ResponseEntity.ok(data);
    }
    
}
