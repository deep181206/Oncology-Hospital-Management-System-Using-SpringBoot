package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.MedicalRecord;

public interface MedicalRecordService {

    MedicalRecord addRecord(MedicalRecord medicalRecord);
    MedicalRecord getRecordById(Long recordId);
    MedicalRecord updateRecord(Long recordId,MedicalRecord updatedRecord);
    List<MedicalRecord> getByPatientId(Long patientId);
    
} 