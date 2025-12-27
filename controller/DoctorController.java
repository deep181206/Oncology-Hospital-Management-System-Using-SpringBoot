package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    
    @Autowired
    private DoctorService doctorService;

    @PostMapping
    public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor){
        Doctor savedDoctor=doctorService.saveDoctor(doctor);
        return new ResponseEntity<> (savedDoctor,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors(){
        List<Doctor> e= doctorService.getAllDoctors();
        if(e.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else{
            return new ResponseEntity<>(e,HttpStatus.OK);
        }
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable("id") Long doctorId){
     return doctorService.getDoctorById(doctorId);
    } 
    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable("id") Long doctorId,@RequestBody Doctor doctor){
       return  doctorService.updateDoctor(doctorId,doctor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Doctor> delete(@PathVariable("id") Long doctorId){
     Doctor e=doctorService.deleteDoctorById(doctorId);
     if(e==null){
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
     }
     else{
        return new ResponseEntity<>(HttpStatus.OK);
     }
    }

    @GetMapping("/page/{page}/{size}")
    public Page<Doctor> getDoctorByPage(@PathVariable int page,@PathVariable int size){
       return doctorService.getDoctorByPage(page,size);
    }


    
}
