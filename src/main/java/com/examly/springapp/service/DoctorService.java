package com.examly.springapp.service;

import com.examly.springapp.model.Doctor;
import java.util.List;
import java.util.Optional;

public interface DoctorService {
    Doctor save(Doctor doctor);
    List<Doctor> findAll();
    Optional<Doctor> findById(Long id);
    void deleteById(Long id);
}