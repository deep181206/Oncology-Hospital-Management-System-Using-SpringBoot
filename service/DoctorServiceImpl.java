package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {
    
    @Autowired
    private DoctorRepository doctorRepository;
     
    @Override
    public Doctor saveDoctor(Doctor doctor){
        return doctorRepository.save(doctor);
    }
    @Override
    public List<Doctor> getAllDoctors(){
        return doctorRepository.findAll();
    }
    @Override
    public Doctor getDoctorById(Long doctorId){
        return doctorRepository.findById(doctorId).orElse(null);
    }
    @Override
    public Doctor updateDoctor(Long doctorId,Doctor doctor){
         Doctor exist=doctorRepository.findById(doctorId).orElse(null);
         if(exist!=null){
            exist.setName(doctor.getName());
            exist.setSpecialization(doctor.getSpecialization());
            exist.setContactNumber(doctor.getContactNumber());
            exist.setEmail(doctor.getEmail());
            exist.setRoomNumber(doctor.getRoomNumber());
            exist.setPhone(doctor.getPhone());
            return doctorRepository.save(exist);
         }
         return null;
    }

    @Override
    public Doctor deleteDoctorById(Long doctorId){
        Doctor d=doctorRepository.findById(doctorId).orElse(null);
        if(d!=null){
            doctorRepository.deleteById(doctorId);
        }
        return d;
    }

    @Override
    public Page<Doctor> getDoctorByPage(int page,int size){
        return doctorRepository.findAll(PageRequest.of(page,size));
    }
} 
