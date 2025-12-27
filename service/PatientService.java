
package com.examly.springapp.service;

import com.examly.springapp.model.Patient;

public interface PatientService{
Patient addPatient(Patient patient);
Patient getPatientById(Long patientId);  
Patient updatePatient(Long patientId,Patient updatedPatient);  
} 
