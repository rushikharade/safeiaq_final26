package com.survey.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.survey.dto.LungOscillometryCountsDTO;
import com.survey.services.LungOscillometryStatsService;


@RestController
@RequestMapping("/api/participants")
@CrossOrigin("*")
public class LungOscillometryStatsController {

    @Autowired
    private LungOscillometryStatsService lungOscillometryStatsService;

    @GetMapping("/lung-oscillometry")
    public LungOscillometryCountsDTO getLungOscillometryCounts() {
        return lungOscillometryStatsService.getLungOscillometryCounts();
    }
}