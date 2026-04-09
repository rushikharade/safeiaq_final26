package com.survey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.survey.services.*;

import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/api/combined-data")
@CrossOrigin("*")
public class CombinedDataController {

    @Autowired
    private GrimmsService grimmsService;

    @Autowired
    private CoTestoService coService;

    @Autowired
    private Co2TestoService co2Service;

    @Autowired
    private RelativeHumidityTestoService relativeHumidityTestoService;

    @Autowired
    private TemperatureTestoService temperatureTestoService;

    @Autowired
    private WindVelocityTestoService windVelocityTestoService;

    @Autowired
    private VocTigerxtService vocTigerxtService;

    /**
     * Fetches all combined data based on region, season, category, subCategory, and criteria.
     */
    @GetMapping("/all")
    public ResponseEntity<Map<String, Object>> getAllCombinedData(
            @RequestParam String region,
            @RequestParam String season,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String subCategory,
            @RequestParam(required = false) String criteria) {

        try {
            Map<String, Object> combinedData = new HashMap<>();

            combinedData.put("grimms", grimmsService.getFilteredGrimms(region, season, category, subCategory, criteria));
            combinedData.put("co", coService.getFilteredCo(region, season, category, subCategory, criteria));
            combinedData.put("co2", co2Service.getFilteredCo2(region, season, category, subCategory, criteria));
            combinedData.put("relativeHumidity", relativeHumidityTestoService.getFilteredRelativeHumidity(region, season, category, subCategory, criteria));
            combinedData.put("temperature", temperatureTestoService.getFilteredTemperature(region, season, category, subCategory, criteria));
            combinedData.put("windVelocity", windVelocityTestoService.getFilteredWindVelocity(region, season, category, subCategory, criteria));
            combinedData.put("vocTigerxt", vocTigerxtService.getFilteredVoc(region, season, category, subCategory, criteria));

            return ResponseEntity.ok(combinedData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(createErrorResponse("Error fetching combined data", e));
        }
    }

    /**
     * Fetches combined data based on region and season only.
     */
    
    @GetMapping("/region-season")
    public ResponseEntity<Map<String, Object>> getAllDataByRegionAndSeason(
            @RequestParam String region,
            @RequestParam String season) {

        try {
            Map<String, Object> combinedData = new HashMap<>();

            combinedData.put("grimms", grimmsService.getFilteredGrimms(region, season, null, null, null));
            combinedData.put("co", coService.getFilteredCo(region, season, null, null, null));
            combinedData.put("co2", co2Service.getFilteredCo2(region, season, null, null, null));
            combinedData.put("relativeHumidity", relativeHumidityTestoService.getFilteredRelativeHumidity(region, season, null, null, null));
            combinedData.put("temperature", temperatureTestoService.getFilteredTemperature(region, season, null, null, null));
            combinedData.put("windVelocity", windVelocityTestoService.getFilteredWindVelocity(region, season, null, null, null));
            combinedData.put("vocTigerxt", vocTigerxtService.getFilteredVoc(region, season, null, null, null));

            return ResponseEntity.ok(combinedData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(createErrorResponse("Error fetching region and season data", e));
        }
    }

    private Map<String, Object> createErrorResponse(String message, Exception e) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("message", message);
        errorResponse.put("error", e.getMessage());
        return errorResponse;
    }

    public VocTigerxtService getVocTigerxtService() {
        return vocTigerxtService;
    }

    public void setVocTigerxtService(VocTigerxtService vocTigerxtService) {
        this.vocTigerxtService = vocTigerxtService;
    }
}


