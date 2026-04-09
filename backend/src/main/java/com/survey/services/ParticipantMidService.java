package com.survey.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.dto.AgeRangeCountsDTO;
import com.survey.entity.ParticipantMid;
import com.survey.repo.ParticipantMidRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipantMidService {

    @Autowired
    private ParticipantMidRepository participantRepository;

    public List<ParticipantMid> getAllParticipants() {
        return participantRepository.findAll();
    }

    public Optional<ParticipantMid> getParticipantById(Long id) {
        return participantRepository.findById(id);
    }

    public ParticipantMid createParticipant(ParticipantMid participant) {
        return participantRepository.save(participant);
    }

    public ParticipantMid updateParticipant(Long id, ParticipantMid participant) {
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

    public Long getTotalParticipantCount() {
        return participantRepository.count();
    }

    public AgeRangeCountsDTO getParticipantCountByAgeRange() {
        List<Object[]> participantCountsByAgeRange = participantRepository.getParticipantCountsByAgeRange();
        if (participantCountsByAgeRange.isEmpty()) {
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
