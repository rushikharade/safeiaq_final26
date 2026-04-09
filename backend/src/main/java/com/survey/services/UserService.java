package com.survey.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.User;
import com.survey.repo.UserRepository;


//UserService.java (Service class)

@Service
public class UserService {
	
    @Autowired
    private UserRepository userRepository;


    public Long getUserIdByEmailAndPassword(String email, String password) {
        User user = userRepository.findByEmailAndPassword(email, password);
        if (user == null) {
            return null; 
        } else if (!user.getPassword().equals(password)) {
            return null; 
        }
        return (long) user.getId();
    }
    
    
   
    public User loginUserr(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }
//     public String registerUser(User user) {
//         if (userRepository.findByEmail(user.getEmail()) != null) {
//             return "User already exists";
//         }
//         userRepository.save(user);
//         return "User registered successfully";
//     }

     public String loginUser(String email, String password) {
         User user = userRepository.findByEmail(email);
         if (user == null) {
             return "Incorrect email";
         } else if (!user.getPassword().equals(password)) {
             return "Incorrect password";
         }
         return "Login successful";
     }
 }


