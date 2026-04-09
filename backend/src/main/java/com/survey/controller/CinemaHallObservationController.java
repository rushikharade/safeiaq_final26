package com.survey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.survey.entity.CinemaHallObservation;
import com.survey.services.CinemaHallObservationService;

import java.util.List;

@RestController
@RequestMapping("/api/cinema-hall-observations")
@CrossOrigin("*")
public class CinemaHallObservationController {

    @Autowired
    private CinemaHallObservationService observationService;

    @PostMapping("/add")
    public CinemaHallObservation createObservation(@RequestBody CinemaHallObservation observation) {
        return observationService.saveObservation(observation);
    }

    @GetMapping("/{id}")
    public CinemaHallObservation getObservationById(@PathVariable Long id) {
        return observationService.getObservationById(id);
    }

    @GetMapping("/all")
    public ResponseEntity<List<CinemaHallObservation>> getAllObservations() {
        List<CinemaHallObservation> observations = observationService.getAllObservations();
        return new ResponseEntity<>(observations, HttpStatus.OK);
    }
//
//    @PostMapping("/daily-survey-completion")
//    public ResponseEntity<List<Object[]>> getDailySurveyCompletionPercentage(@RequestBody String category) {
//        List<Object[]> result = observationService.getDailySurveyCompletedPercentage(category);
//        return new ResponseEntity<>(result, HttpStatus.OK);
//    }
}
