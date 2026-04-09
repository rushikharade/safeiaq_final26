package com.survey.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.dto.AgeRangeCountsDTO;
import com.survey.entity.ParticipantSmall;
import com.survey.repo.ParticipantSmallRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipantSmallService {

    @Autowired
    private ParticipantSmallRepository participantRepository;

    public List<ParticipantSmall> getAllParticipants() {
        return participantRepository.findAll();
    }

    public Optional<ParticipantSmall> getParticipantById(Long id) {
        return participantRepository.findById(id);
    }

    public ParticipantSmall createParticipant(ParticipantSmall participant) {
        return participantRepository.save(participant);
    }

    public ParticipantSmall updateParticipant(Long id, ParticipantSmall participant) {
        if (participantRepository.existsById(id)) {
            participant.setHealthId(id);
            return participantRepository.save(participant);
        } else {
            throw new RuntimeException("Participant not found with id: " + id);
        }
    }

    public void deleteParticipant(Long id) {
        if (participantRepository.existsById(id)) {
            participantRepository.deleteById(id);
        } else {
            throw new RuntimeException("Participant not found with id: " + id);
        }
    }

    // Method to fetch total count of participants
    public Long getTotalParticipantCount() {
        return participantRepository.count();
    }

    // Method to fetch count of participants by age range
    public AgeRangeCountsDTO getParticipantCountByAgeRange() {
        List<Object[]> participantCountsByAgeRange = participantRepository.getParticipantCountsByAgeRange();
        if (participantCountsByAgeRange.get(0) == null) {
            return null;
        }
        return mapToObject(participantCountsByAgeRange.get(0));
    }

    private AgeRangeCountsDTO mapToObject(Object[] result) {
        AgeRangeCountsDTO ageRangeCounts = new AgeRangeCountsDTO();
        ageRangeCounts.setAge6to8Count((Long) result[0]);
        ageRangeCounts.setAge9to13Count((Long) result[1]);
        ageRangeCounts.setAge14to15Count((Long) result[2]);
        ageRangeCounts.setAge16to17Count((Long) result[3]);
        ageRangeCounts.setAge18plusCount((Long) result[4]);
        return ageRangeCounts;
    }
}
