package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService {
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    @Override
    public Doctor save(Doctor doctor) {
        return doctorRepository.save(doctor);
    }
    
    @Override
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }
    
    @Override
    public Optional<Doctor> findById(Long id) {
        return doctorRepository.findById(id);
    }
    
    @Override
    public void deleteById(Long id) {
        doctorRepository.deleteById(id);
    }
}