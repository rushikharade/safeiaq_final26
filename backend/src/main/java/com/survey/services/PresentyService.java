package com.survey.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.survey.entity.Presenty;
import com.survey.repo.PresentyRepository;

@Service
public class PresentyService {

	@Autowired
    private PresentyRepository presentyRepository;

//    public List<Presenty> getAllPresenties() {
//        return presentyRepository.findAll();
//    }
//
//    public Presenty addPresenty(Presenty presenty) {
//        presenty.setStartTime();
//        return presentyRepository.save(presenty);
//    }
//
//    public Presenty updatePresenty(int id, Presenty presenty) {
//        Presenty existingPresenty = presentyRepository.findById(id).orElse(null);
//        if (existingPresenty != null) {
//            existingPresenty.setEmpName(presenty.getEmpName());
//            existingPresenty.setPresentyStatus(presenty.getPresentyStatus());
//            presenty.setStartTime(); // Update startTime on update as well
//            return presentyRepository.save(existingPresenty);
//        }
//        return null; // Or throw an exception if you prefer
//    }
	
	public List<Presenty> getAllPresenties() {
        return presentyRepository.findAll();
    }

    public Presenty addPresenty(Presenty presenty) {
        presenty.setStartTime(LocalDateTime.now());
        return presentyRepository.save(presenty);
    }
}
