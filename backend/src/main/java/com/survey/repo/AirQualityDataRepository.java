package com.survey.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.survey.entity.AirQualityData;

public interface AirQualityDataRepository extends JpaRepository<AirQualityData, Long> {
    @Query(value = "SELECT COUNT(*) FROM School", nativeQuery = true)
    int countAll();
    
    
    List<AirQualityData> findAll();
    

	AirQualityData save(AirQualityData airQualityData);
//	@Query(value = "(select count(*) from date_wise_survey where category= :category and date=Date(now()/"
//			+ "select count(*) from location where category= :category)*100)",  nativeQuery = true)
//	List<Object[]> getDailySurveyCompletedPercentage(@Param("category")String category);

}
