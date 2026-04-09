package com.survey.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.survey.entity.Residential;
import com.survey.services.ResidentialService;

@RestController
@RequestMapping("/residentials")
@CrossOrigin
public class ResidentialController {

    @Autowired
    private ResidentialService residentialService;

    @PostMapping("/add")
    public Residential createResidential(@RequestBody Residential residential) {
        return residentialService.createResidential(residential);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Residential>> getAllResidentials() {
        List<Residential> residentials = residentialService.getAllResidentials();
        return new ResponseEntity<>(residentials, HttpStatus.OK);
    }
}

