package com.survey.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.survey.entity.User;


public interface UserRepository extends JpaRepository<User, Integer>{

	  User findByEmail(String email);
	    /**
	     * @author Aditya Wakle
	     * working fine
	     * @return
	     */
	  User findByEmailAndPassword(String email, String password);
}
