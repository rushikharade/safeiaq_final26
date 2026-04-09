package com.survey.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.Residential;
import com.survey.repo.ResidentialRepository;

@Service
public class ResidentialService {

    @Autowired
    private ResidentialRepository residentialRepository;

    public Residential createResidential(Residential residential) {
        return residentialRepository.save(residential);
    }
    public List<Residential> getAllResidentials() {
        return residentialRepository.findAll();
    }
    // Add other business logic methods as needed
}

