package com.survey.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.survey.entity.ParticipantMid;
import com.survey.enums.Gender;

@Repository
public interface ParticipantMidRepository extends JpaRepository<ParticipantMid, Long> {

    /** 
     * Get participant counts by age range.
     * @return An array containing counts of participants by age range.
     */
	@Query("SELECT COUNT(CASE WHEN p.age BETWEEN 6 AND 8 THEN 1 END) AS age6to8Count, "
	         + "COUNT(CASE WHEN p.age BETWEEN 9 AND 13 THEN 1 END) AS age9to13Count, "
	         + "COUNT(CASE WHEN p.age BETWEEN 14 AND 15 THEN 1 END) AS age14to15Count, "
	         + "COUNT(CASE WHEN p.age BETWEEN 16 AND 17 THEN 1 END) AS age16to17Count, "
	         + "COUNT(CASE WHEN p.age >= 18 THEN 1 END) AS age18plusCount "
	         + "FROM ParticipantMid p")
	    List<Object[]> getParticipantCountsByAgeRange();

    /** 
     * Count participants by gender.
     * @param gender The gender to count.
     * @return The count of participants with the specified gender.
     */
    Long countByGender(Gender gender);
    
    /** 
     * Count participants by lung oscillometry results.
     * @param lungOscillometry The lung oscillometry result to count.
     * @return The count of participants with the specified lung oscillometry result.
     */
    long countByLungOscillometry(String lungOscillometry);
}


//package com.survey.repo;
//
//import java.util.List;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.stereotype.Repository;
//
//import com.survey.entity.ParticipantMid;
//import com.survey.enums.Gender;
//
//@Repository
//public interface ParticipantMidRepository extends JpaRepository<ParticipantMid, Long> {
//
//    @Query(value = "SELECT\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 6 AND 8, 1, NULL)) AS age6to8Count,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 9 AND 13, 1, NULL)) AS age9to13Count,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 14 AND 15, 1, NULL)) AS age14to15Count,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 16 AND 17, 1, NULL)) AS age16to17Count,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) >= 18, 1, NULL)) AS age18plusCount\r\n"
//            + "FROM participant_mid", nativeQuery = true)
//    
//    List<Object[]> getParticipantCountsByAgeRange();
//
//    Long countByGender(Gender gender);
//    
//    long countByLungOscillometry(String lungOscillometry);
//
//    }
//
