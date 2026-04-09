package com.survey.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.dto.AgeRangeCountsDTO;

@Service
public class AggregatedAgeRangeCountsService {

    @Autowired
    private ParticipantAdultService adultService;

    @Autowired
    private ParticipantMidService midService;

    @Autowired
    private ParticipantSmallService smallService;

    public AgeRangeCountsDTO getAggregatedCounts() {
        AgeRangeCountsDTO aggregatedCounts = new AgeRangeCountsDTO();

        // Fetch counts for each age range from respective services and set them in the aggregatedCounts DTO
        aggregatedCounts.setAge6to8Count(adultService.getParticipantCountByAgeRange().getAge6to8Count() 
                                         + midService.getParticipantCountByAgeRange().getAge6to8Count() 
                                         + smallService.getParticipantCountByAgeRange().getAge6to8Count());
        
        aggregatedCounts.setAge9to13Count(adultService.getParticipantCountByAgeRange().getAge9to13Count() 
                                         + midService.getParticipantCountByAgeRange().getAge9to13Count() 
                                         + smallService.getParticipantCountByAgeRange().getAge9to13Count());
        
        aggregatedCounts.setAge14to15Count(adultService.getParticipantCountByAgeRange().getAge14to15Count() 
                                          + midService.getParticipantCountByAgeRange().getAge14to15Count() 
                                          + smallService.getParticipantCountByAgeRange().getAge14to15Count());

        // Add counts for participants aged 16 to 17
        aggregatedCounts.setAge16to17Count(adultService.getParticipantCountByAgeRange().getAge16to17Count() 
                                          + midService.getParticipantCountByAgeRange().getAge16to17Count() 
                                          + smallService.getParticipantCountByAgeRange().getAge16to17Count());

        // Add counts for participants aged 18 and above
        aggregatedCounts.setAge18plusCount(adultService.getParticipantCountByAgeRange().getAge18plusCount() 
                                           + midService.getParticipantCountByAgeRange().getAge18plusCount() 
                                           + smallService.getParticipantCountByAgeRange().getAge18plusCount());

        // Calculate total count from all three tables combined
        Long totalParticipantCount = adultService.getTotalParticipantCount() 
                                     + midService.getTotalParticipantCount() 
                                     + smallService.getTotalParticipantCount();
        
        // Set the total count in the aggregatedCounts DTO
        aggregatedCounts.setTotalParticipantCount(totalParticipantCount);

        return aggregatedCounts;
    }

}
