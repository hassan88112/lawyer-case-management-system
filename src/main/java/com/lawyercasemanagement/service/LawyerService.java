package com.lawyercasemanagement.service;

import com.lawyercasemanagement.model.Lawyer;
import com.lawyercasemanagement.repository.LawyerRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class LawyerService {

    private final LawyerRepository lawyerRepository;

    public LawyerService(LawyerRepository lawyerRepository) {
        this.lawyerRepository = lawyerRepository;
    }

    public List<Lawyer> findAllLawyers() {
        return lawyerRepository.findAll();
    }
}
