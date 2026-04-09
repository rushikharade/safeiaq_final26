package com.survey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.survey.entity.Presenty;
import com.survey.services.PresentyService;

@RestController
@RequestMapping("/presenty")
@CrossOrigin("*")
public class PresentyController {

	@Autowired
    private PresentyService presentyService;

	@GetMapping
    public List<Presenty> getAllPresenties() {
        return presentyService.getAllPresenties();
    }

    @PostMapping
    public Presenty addPresenty(@RequestBody Presenty presenty) {
        return presentyService.addPresenty(presenty);
    }
    
//    {
//        "id":2,
//        "empName":"bella",
//        "presentyStatus":"present",
//        "day":"2"
//     }
}