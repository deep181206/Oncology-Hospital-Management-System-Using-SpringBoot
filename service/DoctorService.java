package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Doctor;

public interface DoctorService {
Doctor saveDoctor(Doctor doctor);
List<Doctor> getAllDoctors();
Doctor getDoctorById(Long doctorId);
Doctor updateDoctor(Long doctorId,Doctor doctor);
Doctor deleteDoctorById(Long doctorId);
Page<Doctor> getDoctorByPage(int page,int size);
} 
