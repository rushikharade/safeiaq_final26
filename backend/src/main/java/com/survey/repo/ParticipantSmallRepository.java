
package com.survey.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.survey.entity.ParticipantSmall;
import com.survey.enums.Gender;

@Repository
public interface ParticipantSmallRepository extends JpaRepository<ParticipantSmall, Long> {

    @Query(value = "SELECT\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 6 AND 8, 1, NULL)) AS age6to8Count,\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 9 AND 13, 1, NULL)) AS age9to13Count,\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 14 AND 15, 1, NULL)) AS age14to15Count,\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 16 AND 17, 1, NULL)) AS age16to17Count,\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) >= 18, 1, NULL)) AS age18plusCount\r\n"
            + "FROM participant_small", nativeQuery = true)
    List<Object[]> getParticipantCountsByAgeRange();

    Long countByGender(Gender gender);
    
    long countByLungOscillometry(String lungOscillometry);
}

//package com.survey.repo;
//
//import java.util.List;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.stereotype.Repository;
//
//import com.survey.entity.ParticipantSmall;
//import com.survey.enums.Gender;
//
//@Repository
//public interface ParticipantSmallRepository extends JpaRepository<ParticipantSmall, Long> {
//
//    @Query(value = "SELECT\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 6 AND 8, 1, NULL)) AS age6to8Count,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 9 AND 13, 1, NULL)) AS age9to13Count,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 14 AND 15, 1, NULL)) AS age14to15Count,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 16 AND 17, 1, NULL)) AS age16to17Count,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) >= 18, 1, NULL)) AS age18plusCount\r\n"
//            + "FROM participant_small", nativeQuery = true)
//    
//    
//    List<Object[]> getParticipantCountsByAgeRange();
//
//    Long countByGender(Gender gender);
//    
//    long countByLungOscillometry(String lungOscillometry);
//
//    
//}
