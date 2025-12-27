package com.examly.springapp.controller;

import java.util.List;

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

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.service.MedicalRecordService;

@RestController
@RequestMapping("/medicalrecords")
public class MedicalRecordController {
    
    @Autowired
    private MedicalRecordService medicalRecordService;

    @PostMapping
    public ResponseEntity<MedicalRecord> addRecord(@RequestBody MedicalRecord medicalRecord){
        MedicalRecord m=medicalRecordService.addRecord(medicalRecord);
        return new ResponseEntity<>(m,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public MedicalRecord getRecordById(@PathVariable Long id){
        return medicalRecordService.getRecordById(id);
         
    }

    @PutMapping("/{id}")
    public MedicalRecord updateRecord(@PathVariable Long id,@RequestBody MedicalRecord updatedRecord ){
return medicalRecordService.updateRecord(id,updatedRecord);
    }

    @GetMapping("/patient/{id}")
    public ResponseEntity<?> getByPatientId(@PathVariable("id") Long patientId){
        List<MedicalRecord> list=medicalRecordService.getByPatientId(patientId);
        if(list.isEmpty()){
        return  ResponseEntity.status(HttpStatus.NO_CONTENT).body("No medical records found");
        }
        return  ResponseEntity.ok(list);
    }

}
