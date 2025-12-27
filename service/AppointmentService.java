package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.Appointment;

public interface AppointmentService {

    Appointment addAppointment(Appointment appointment);
    List<Appointment> getAppointmentsByStatus(String status);
    Optional<Appointment> getAppointmentById(Long appointmentId);
    Appointment updateAppointmentById(Long appointmentId,Appointment updatedAppointment);
    
} 