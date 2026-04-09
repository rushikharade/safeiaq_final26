package com.survey.repo;

import com.survey.dto.CombinedDataDTO;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CombinedDataRepository {
    List<CombinedDataDTO> fetchCombinedData(String category, String criteria);
}
