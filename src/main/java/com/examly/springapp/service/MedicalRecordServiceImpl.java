package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;
import java.util.List;
import java.util.Optional;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {
    
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;
    
    @Override
    public MedicalRecord save(MedicalRecord medicalRecord) {
        return medicalRecordRepository.save(medicalRecord);
    }
    
    @Override
    public List<MedicalRecord> findAll() {
        return medicalRecordRepository.findAll();
    }
    
    @Override
    public Optional<MedicalRecord> findById(Long id) {
        return medicalRecordRepository.findById(id);
    }
    
    @Override
    public void deleteById(Long id) {
        medicalRecordRepository.deleteById(id);
    }
}