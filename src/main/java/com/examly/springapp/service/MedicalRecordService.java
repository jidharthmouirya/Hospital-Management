package com.examly.springapp.service;

import com.examly.springapp.model.MedicalRecord;
import java.util.List;
import java.util.Optional;

public interface MedicalRecordService {
    MedicalRecord save(MedicalRecord medicalRecord);
    List<MedicalRecord> findAll();
    Optional<MedicalRecord> findById(Long id);
    void deleteById(Long id);
}