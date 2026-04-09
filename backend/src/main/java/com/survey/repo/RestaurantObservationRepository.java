package com.survey.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.survey.entity.RestaurantObservation;

@Repository
public interface RestaurantObservationRepository extends JpaRepository<RestaurantObservation, Long> {
	
//	@Query(value = "(select count(*) from date_wise_survey where category= :category and date=Date(now()/"
//			+ "select count(*) from location where category= :category)*100)",  nativeQuery = true)
//	List<Object[]> getDailySurveyCompletedPercentage(@Param("category")String category);
	
    long count();

}

