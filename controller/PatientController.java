package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Patient;
import com.examly.springapp.service.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientController {
    
  @Autowired

  private PatientService patientService;

  @PostMapping
  public ResponseEntity<Patient> addPatient(@RequestBody Patient patient){
 Patient saved= patientService.addPatient(patient);
 
  return new ResponseEntity<>(saved,HttpStatus.CREATED);
 
  }


    @GetMapping("/{id}")
     public Patient getPatient(@PathVariable("id") Long patientId ){
       return patientService.getPatientById(patientId);

     }

     @PutMapping("/{id}")
     public Patient updatePatient(@PathVariable("id") Long patientId,@RequestBody Patient updatedPatient){
      return patientService.updatePatient(patientId, updatedPatient);
     }
}
