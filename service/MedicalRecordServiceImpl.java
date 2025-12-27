package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {
    
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Override
    public MedicalRecord addRecord(MedicalRecord medicalRecord){
        return medicalRecordRepository.save(medicalRecord);
    }

    @Override 
    public MedicalRecord getRecordById(Long recordId){
        return medicalRecordRepository.findById(recordId).orElse(null);
    }

    @Override
    public MedicalRecord updateRecord(Long recordId,MedicalRecord updatedRecord){
        MedicalRecord exist=medicalRecordRepository.findById(recordId).orElse(null);
        if(exist!=null){
          exist.setDiagnosis(updatedRecord.getDiagnosis());
          exist.setPrescription(updatedRecord.getPrescription());
          exist.setPatient(updatedRecord.getPatient());
          return medicalRecordRepository.save(exist);
        }
        return null;
    }

    @Override
    public List<MedicalRecord> getByPatientId(Long patientId){
      return medicalRecordRepository.findByPatientPatientId(patientId);
    }
}
