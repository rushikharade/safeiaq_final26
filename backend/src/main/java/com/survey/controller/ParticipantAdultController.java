package com.survey.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.survey.dto.AgeRangeCountsDTO;
import com.survey.entity.ParticipantAdult;
import com.survey.services.ParticipantAdultService;

import java.util.List;

@RestController
@RequestMapping("/adult/participants")
@CrossOrigin("*")
public class ParticipantAdultController {

    @Autowired
    private ParticipantAdultService participantService;

    // Endpoint to retrieve all participants
    @GetMapping("/all")
    public ResponseEntity<List<ParticipantAdult>> getAllParticipants() {
        List<ParticipantAdult> participants = participantService.getAllParticipants();
        return new ResponseEntity<>(participants, HttpStatus.OK);
    }

    // Endpoint to create a new participant
    @PostMapping("/add")
    public ResponseEntity<ParticipantAdult> createParticipant(@RequestBody ParticipantAdult participant) {
        ParticipantAdult createdParticipant = participantService.createParticipant(participant);
        return new ResponseEntity<>(createdParticipant, HttpStatus.CREATED);
    }

//    // Endpoint to update an existing participant
//    @PutMapping("/{id}")
//    public ResponseEntity<ParticipantAdult> updateParticipant(@PathVariable("id") Long id, @RequestBody ParticipantAdult participant) {
//        ParticipantAdult updatedParticipant = participantService.updateParticipant(id, participant);
//        if (updatedParticipant != null) {
//            return new ResponseEntity<>(updatedParticipant, HttpStatus.OK);
//        } else {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//    }

    // Endpoint to delete a participant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParticipant(@PathVariable("id") Long id) {
        participantService.deleteParticipant(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // Endpoint to get total count of participants
    @GetMapping("/count")
    public ResponseEntity<Long> getTotalParticipantCount() {
        Long totalCount = participantService.getTotalParticipantCount();
        return new ResponseEntity<>(totalCount, HttpStatus.OK);
    }

    // Endpoint to get count of participants by age range
    @GetMapping("/countByAgeRange")
    public ResponseEntity<AgeRangeCountsDTO> getParticipantCountByAgeRange() {
        AgeRangeCountsDTO participantCountByAgeRange = participantService.getParticipantCountByAgeRange();
        return new ResponseEntity<>(participantCountByAgeRange, HttpStatus.OK);
    }
}
