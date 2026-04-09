package com.survey.repo;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.survey.dto.AqiCaaqmsDataDTO;
import com.survey.entity.AqiCaaqmsData;

@Repository
public interface AqiCaaqmsDataRepository extends JpaRepository<AqiCaaqmsData, Long> {

    @Query("SELECT new com.example.AqiCaaqmsDataDTO(a.locationId, a.aqiInstrumentBased, a.aqiCaaqms) " +
           "FROM AqiCaaqmsData a WHERE a.region = :region AND a.season = :season")
    List<AqiCaaqmsDataDTO> findDataByRegionAndSeason(String region, String season);
}
