package com.survey.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.survey.entity.CinemaHallObservation;

@Repository
public interface CinemaHallObservationRepository extends JpaRepository<CinemaHallObservation, Long> {
//    @Query(value = "(select count(*) from date_wise_survey where category= 'Cinema hall' and date=Date(now())/\r\n"
//    		+ "(select count(*) from location where category= 'Cinema hall' ))", nativeQuery = true)
//    List<Object[]> getDailySurveyCompletedPercentage(@Param("Cinema hall") String category);
}
