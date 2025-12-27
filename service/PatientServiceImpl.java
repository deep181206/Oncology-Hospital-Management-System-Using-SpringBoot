package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService {
    
    @Autowired
    private PatientRepository patientRepository;

    @Override
    public Patient addPatient(Patient patient){
        return patientRepository.save(patient);
    }

    @Override
    public Patient getPatientById(Long patientId){
        return patientRepository.findById(patientId).orElse(null);
    }

    @Override
    public Patient updatePatient(Long patientId,Patient updatedPatient){
        Patient patient=patientRepository.findById(patientId).orElse(null);
        if(patient!=null){
            patient.setName(updatedPatient.getName());
            patient.setPhone(updatedPatient.getPhone());
            patient.setAddress(updatedPatient.getAddress());
            patient.setAge(updatedPatient.getAge());
            patient.setEmail(updatedPatient.getEmail());
            return  patientRepository.save(patient);
        }
        return null;
        
        
    }

}

