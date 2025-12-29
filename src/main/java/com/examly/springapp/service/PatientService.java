package com.examly.springapp.service;

import com.examly.springapp.model.Patient;
import java.util.List;
import java.util.Optional;

public interface PatientService {
    Patient save(Patient patient);
    List<Patient> findAll();
    Optional<Patient> findById(Long id);
    void deleteById(Long id);
}