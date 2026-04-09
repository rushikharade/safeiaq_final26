package com.survey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.survey.entity.OfficeB;
import com.survey.services.OfficeBService;

import java.util.List;

@RestController
@RequestMapping("/api/officeb")
@CrossOrigin("*")
public class OfficeBController {
    @Autowired

    private OfficeBService officeBService;
    
   public OfficeBController(OfficeBService officeBService) {
        this.officeBService = officeBService;
    }

    @PostMapping("/add")
    public ResponseEntity<OfficeB> createOfficeB(@RequestBody OfficeB officeB) {
        OfficeB newOfficeB = officeBService.createOfficeB(officeB);
        return new ResponseEntity<>(newOfficeB, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<OfficeB>> getAllOfficeB() {
        List<OfficeB> officeBList = officeBService.getAllOfficeB();
        return new ResponseEntity<>(officeBList, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOfficeB(@PathVariable Long id) {
        officeBService.deleteOfficeB(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
