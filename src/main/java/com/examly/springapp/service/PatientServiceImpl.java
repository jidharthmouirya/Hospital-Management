package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;
import java.util.List;
import java.util.Optional;

@Service
public class PatientServiceImpl implements PatientService {
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Override
    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }
    
    @Override
    public List<Patient> findAll() {
        return patientRepository.findAll();
    }
    
    @Override
    public Optional<Patient> findById(Long id) {
        return patientRepository.findById(id);
    }
    
    @Override
    public void deleteById(Long id) {
        patientRepository.deleteById(id);
    }
}