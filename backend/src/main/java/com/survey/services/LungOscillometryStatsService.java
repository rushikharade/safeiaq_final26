package com.survey.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.dto.LungOscillometryCountsDTO;
import com.survey.repo.ParticipantAdultRepository;
import com.survey.repo.ParticipantMidRepository;
import com.survey.repo.ParticipantSmallRepository;




@Service
public class LungOscillometryStatsService {

    @Autowired
    private ParticipantAdultRepository adultRepository;

    @Autowired
    private ParticipantMidRepository midRepository;

    @Autowired
    private ParticipantSmallRepository smallRepository;

    public LungOscillometryCountsDTO getLungOscillometryCounts() {
        long performedCount = adultRepository.countByLungOscillometry("Performed")
                + midRepository.countByLungOscillometry("Performed")
                + smallRepository.countByLungOscillometry("Performed");

        long notPerformedCount = adultRepository.countByLungOscillometry("NotPerformed")
                + midRepository.countByLungOscillometry("NotPerformed")
                + smallRepository.countByLungOscillometry("NotPerformed");

        return new LungOscillometryCountsDTO(performedCount, notPerformedCount);
    }
}