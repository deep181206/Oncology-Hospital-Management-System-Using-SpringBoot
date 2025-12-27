package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    
    private AppointmentService appointmentService;

    AppointmentController(AppointmentService appointmentService){
      this.appointmentService= appointmentService;
    }

    @PostMapping
    public ResponseEntity<Appointment> addAppointment(@RequestBody Appointment appointment){
        Appointment b=appointmentService.addAppointment(appointment);
        return new ResponseEntity<>(b,HttpStatus.CREATED);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentByStatus(@PathVariable String status){
        List<Appointment> exist=appointmentService.getAppointmentsByStatus(status);
       if(exist.isEmpty()){
           return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else{
           return new ResponseEntity<>(exist,HttpStatus.OK);
       }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable("id") Long appointmentId){
        Optional<Appointment> b=appointmentService.getAppointmentById(appointmentId);
        if(b.isPresent()){

            return new ResponseEntity<>(b.get(),HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
     
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable("id") Long appointmentId,@RequestBody Appointment updatedAppointment){
        Appointment u=appointmentService.updateAppointmentById(appointmentId, updatedAppointment);
        return new ResponseEntity<>(u,HttpStatus.OK);
    }
    
}
