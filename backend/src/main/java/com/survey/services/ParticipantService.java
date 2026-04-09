package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.repo.ParticipantAdultRepository;
import com.survey.repo.ParticipantMidRepository;
import com.survey.repo.ParticipantSmallRepository;

@Service
public class ParticipantService {

    @Autowired
    private ParticipantAdultRepository adultRepository;

    @Autowired
    private ParticipantMidRepository midRepository;

    @Autowired
    private ParticipantSmallRepository smallRepository;

    // Method to combine age range counts from all tables
    public List<Object[]> getCombinedParticipantCountsByAgeRange() {
        List<Object[]> adultCounts = adultRepository.getParticipantCountsByAgeRange();
        List<Object[]> midCounts = midRepository.getParticipantCountsByAgeRange();
        List<Object[]> smallCounts = smallRepository.getParticipantCountsByAgeRange();

        // Logic to combine counts from all three tables
        // Combine age ranges here by iterating through the results and summing them

        List<Object[]> combinedCounts = null;
		// Example: Return combined results (this will require proper combination logic)
        return combinedCounts;
    }

    // Method to get total participant count across all three tables
    public long getTotalParticipantCount() {
        long adultCount = adultRepository.count();
        long midCount = midRepository.count();
        long smallCount = smallRepository.count();

        return adultCount + midCount + smallCount;
    }
}

