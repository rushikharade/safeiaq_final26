package com.survey.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.survey.entity.ParticipantAdult;
import com.survey.enums.Gender;

public interface ParticipantAdultRepository extends JpaRepository<ParticipantAdult, Long> {

    @Query(value = "SELECT\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 6 AND 8, 1, NULL)) AS age_6_8,\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 9 AND 13, 1, NULL)) AS age_9_13,\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 14 AND 15, 1, NULL)) AS age_14_15,\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 16 AND 17, 1, NULL)) AS age_16_17,\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) = 18, 1, NULL)) AS age_18,\r\n"
            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) >= 18, 1, NULL)) AS age_18_plus,\r\n"
            + "    COUNT(*) AS total_participants\r\n"
            + "FROM participant_adult",
            nativeQuery = true)
    List<Object[]> getParticipantCountsByAgeRange();

    Long countByGender(Gender gender);
    
    long countByLungOscillometry(String lungOscillometry);


}



//package com.survey.repo;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import com.survey.dto.AgeRangeCountsDTO;
//import com.survey.entity.ParticipantAdult;
//
//public interface ParticipantAdultRepository   extends JpaRepository<ParticipantAdult, Long> {
//
////	List<ParticipantAdult> findAll();
//
////	boolean existsById(Long id);
////
////	Optional<ParticipantAdult> findById(Long id);
////
////	@SuppressWarnings("unchecked")
////	ParticipantAdult save(ParticipantAdult participant);
////
////	void deleteById(Long id);
//	
////	@Query("SELECT COUNT(pa) FROM participant_adult pa WHERE FUNCTION('DATEDIFF', CURRENT_DATE(), pa.date_of_birth) / 365 >= :minAge AND FUNCTION('DATEDIFF', CURRENT_DATE(), pa.date_of_birth) / 365 <= :maxAge")
////	Long countByAgeRange(@Param("minAge") int minAge, @Param("maxAge") int maxAge);
////
////    @Query("SELECT COUNT(pa) FROM participant_adult pa")
////    Long countAllParticipants();
//	 @Query(value = "SELECT\r\n"
//	 		+ "			    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 6 AND 8, 1, NULL)) AS age_6_8,\r\n"
//	 		+ "			    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 9 AND 13, 1, NULL)) AS age_9_13,\r\n"
//	 		+ "			    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 14 AND 15, 1, NULL)) AS age_14_15,\r\n"
//	 		+ "			    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 16 AND 17, 1, NULL)) AS age_16_17,\r\n"
//	 		+ "			    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) >= 18, 1, NULL)) AS age_18_plus\r\n"
//	 		+ "			FROM participant_adult\r\n"
//	 		+ "			GROUP BY ''",
//	            nativeQuery = true)
//	    List<Object[]> getParticipantCountsByAgeRange();
//}

//
//package com.survey.repo;
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//
//import com.survey.entity.ParticipantAdult;
//import com.survey.enums.Gender;
//
//public interface ParticipantAdultRepository extends JpaRepository<ParticipantAdult, Long> {
//
//    @Query(value = "SELECT\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 6 AND 8, 1, NULL)) AS age_6_8,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 9 AND 13, 1, NULL)) AS age_9_13,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 14 AND 15, 1, NULL)) AS age_14_15,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) BETWEEN 16 AND 17, 1, NULL)) AS age_16_17,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) = 18, 1, NULL)) AS age_18,\r\n"
//            + "    COUNT(IF(TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) >= 18, 1, NULL)) AS age_18_plus,\r\n"
//            + "    COUNT(*) AS total_participants\r\n"
//            + "FROM participant_adult",
//            nativeQuery = true)
//    List<Object[]> getParticipantCountsByAgeRange();
//
//    Long countByGender(Gender gender);
//    
//    long countByLungOscillometry(String lungOscillometry);
//
//
//}
