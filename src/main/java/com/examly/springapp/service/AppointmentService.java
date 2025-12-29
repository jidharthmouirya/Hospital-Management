package com.examly.springapp.service;

import com.examly.springapp.model.Appointment;
import java.util.List;
import java.util.Optional;

public interface AppointmentService {
    Appointment save(Appointment appointment);
    List<Appointment> findAll();
    Optional<Appointment> findById(Long id);
    void deleteById(Long id);
}