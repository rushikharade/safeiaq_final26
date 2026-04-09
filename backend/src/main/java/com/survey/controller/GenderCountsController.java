package com.survey.controller;

import com.survey.dto.GenderCountsDTO;
import com.survey.services.GenderCountsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/genderCounts")
@CrossOrigin("*")
public class GenderCountsController {

    @Autowired
    private GenderCountsService genderCountsService;

    @GetMapping
    public ResponseEntity<GenderCountsDTO> getGenderCounts() {
        GenderCountsDTO genderCounts = genderCountsService.getGenderCounts();
        return new ResponseEntity<>(genderCounts, HttpStatus.OK);
    }
}
