package com.survey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.survey.entity.ContactForm;
import com.survey.services.EmailService;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin("*")
public class ContactController {

    @Autowired
    private EmailService emailService;

    @PostMapping
    public ResponseEntity<String> sendContactForm(@RequestBody ContactForm contactForm) {
        if (contactForm.getName().isEmpty() || contactForm.getEmail().isEmpty() || contactForm.getMessage().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("All fields are required.");
        }

        try {
            emailService.sendEmail(
                "rigvedtupsakhare@gmail.com",  // Your email
                "New Contact Form Submission",
                String.format("Name: %s%nEmail: %s%nMessage: %s", 
                    contactForm.getName(), 
                    contactForm.getEmail(), 
                    contactForm.getMessage()
                )
            );
            return ResponseEntity.ok("Message sent successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to send the message.");
        }
    }
}
