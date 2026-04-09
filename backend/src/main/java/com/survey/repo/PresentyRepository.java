package com.survey.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.survey.entity.Presenty;



@Repository
public interface PresentyRepository extends JpaRepository<Presenty, Integer> {

	@Query(value = "SELECT employee_id FROM presenty WHERE DATE(start_time) = DATE(:localDateTime)", nativeQuery = true)
    List<Integer> findAllTakenEmployee(@Param("localDateTime") LocalDateTime localDateTime);
	
	@Query(value = "SELECT count(*) FROM presenty WHERE DATE(start_time) = DATE(:localDateTime) and user_id = :userId", nativeQuery = true)
    int findAllTakenEmployeeByUserId(@Param("localDateTime") LocalDateTime localDateTime,@Param("userId") int userId);
	

	@Query(value = "SELECT * FROM presenty WHERE DATE(start_time) = DATE(:localDateTime) and employee_id= :empid Limit 1", nativeQuery = true)
	Presenty findEmpPresentyRecord(@Param("localDateTime") LocalDateTime localDateTime,@Param("empid") int empid);
}