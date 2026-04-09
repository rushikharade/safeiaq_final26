package com.survey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.survey.dto.AgeRangeCountsDTO;
import com.survey.services.AggregatedAgeRangeCountsService;

@RestController
@RequestMapping("/aggregatedCounts")
@CrossOrigin("*")
public class AggregatedCountsController {

    @Autowired
    private AggregatedAgeRangeCountsService aggregatedAgeRangeCountsService;

    @GetMapping
    public ResponseEntity<AgeRangeCountsDTO> getAggregatedCounts() {
        AgeRangeCountsDTO aggregatedCounts = aggregatedAgeRangeCountsService.getAggregatedCounts();
        
        // Calculate total participant count including age 18
        Long totalParticipantCount = aggregatedCounts.getAge6to8Count() +
                                      aggregatedCounts.getAge9to13Count() +
                                      aggregatedCounts.getAge14to15Count() +
                                      aggregatedCounts.getAge16to17Count() +
                                      aggregatedCounts.getAge18Count() +  // Include age 18 here
                                      aggregatedCounts.getAge18plusCount();
        
        // Set the total participant count in the DTO
        aggregatedCounts.setTotalParticipantCount(totalParticipantCount);
        
        return new ResponseEntity<>(aggregatedCounts, HttpStatus.OK);
    }

}
