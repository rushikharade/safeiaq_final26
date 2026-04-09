package com.survey.services;

import com.survey.dto.GenderCountsDTO;
import com.survey.enums.Gender;
import com.survey.repo.ParticipantAdultRepository;
import com.survey.repo.ParticipantMidRepository;
import com.survey.repo.ParticipantSmallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GenderCountsService {

    @Autowired
    private ParticipantAdultRepository participantAdultRepository;

    @Autowired
    private ParticipantMidRepository participantMidRepository;

    @Autowired
    private ParticipantSmallRepository participantSmallRepository;

    public GenderCountsDTO getGenderCounts() {
        Long maleCount = participantAdultRepository.countByGender(Gender.Male)
                + participantMidRepository.countByGender(Gender.Male)
                + participantSmallRepository.countByGender(Gender.Male);

        Long femaleCount = participantAdultRepository.countByGender(Gender.Female)
                + participantMidRepository.countByGender(Gender.Female)
                + participantSmallRepository.countByGender(Gender.Female);

        Long otherCount = participantAdultRepository.countByGender(Gender.Others)
                + participantMidRepository.countByGender(Gender.Others)
                + participantSmallRepository.countByGender(Gender.Others);

        Long doNotWantToDiscloseCount = participantAdultRepository.countByGender(Gender.Do_not_want_to_disclose)
                + participantMidRepository.countByGender(Gender.Do_not_want_to_disclose)
                + participantSmallRepository.countByGender(Gender.Do_not_want_to_disclose);

        return new GenderCountsDTO(maleCount, femaleCount, otherCount);
    }
}
