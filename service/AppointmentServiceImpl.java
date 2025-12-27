package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.repository.AppointmentRepository;
@Service
public class AppointmentServiceImpl implements AppointmentService {
    
    private AppointmentRepository appointmentRepository;

    AppointmentServiceImpl(AppointmentRepository appointmentRepository){
        this.appointmentRepository=appointmentRepository;
    }

    @Override
    public Appointment  addAppointment(Appointment appointment){
        return appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> getAppointmentsByStatus(String status){
        return appointmentRepository.findByStatus(status);
    }

    @Override
    public Optional<Appointment> getAppointmentById(Long appointmentId){
        return appointmentRepository.findById(appointmentId);
    }

    @Override
    public Appointment updateAppointmentById(Long appointmentId,Appointment updatedAppointment){
        Appointment exist= appointmentRepository.findById(appointmentId).orElse(null);
        if(exist!=null){
            exist.setAppointmentTime(updatedAppointment.getAppointmentTime());
            exist.setStatus(updatedAppointment.getStatus());
            exist.setNotes(updatedAppointment.getNotes());
            exist.setDoctor(updatedAppointment.getDoctor());
            exist.setPatient(updatedAppointment.getPatient());
            return appointmentRepository.save(exist);

        }
        return null;
    }
}
