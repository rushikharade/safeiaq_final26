package com.survey.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.survey.entity.Employee;


public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

	//Employee findByEmpNo(int empNo);

	Optional<Employee> findById(Long id);
	
	//  Employee findByEmpNo(String string);

	Employee findByEmpNo(String empNo);
}
