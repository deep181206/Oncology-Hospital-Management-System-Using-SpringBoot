package com.examly.springapp.model;

import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import java.util.Date;


import com.fasterxml.jackson.annotation.JsonFormat;
@Entity
public class Appointment {
    public Appointment(){}



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;
    @ManyToOne
    private Patient patient; 
    @ManyToOne
    private Doctor doctor;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Date appointmentTime;
    private String status;
    private String notes;

    

    public Appointment(Long id, Patient patient, Doctor doctor, Date appointmentTime, String status
    ,String notes) {
        this.appointmentId = id;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.notes=notes;
    }
    public Long getAppointmentId(){
        return appointmentId;
    }
    public void setAppointmentId(Long id){
        this.appointmentId=id;
    }

    public Patient getPatient(){
        return patient;
    }
    public void setPatient(Patient patient){
       this.patient=patient;
    }

    public Doctor getDoctor(){
        return doctor;
    }
    public void setDoctor(Doctor doctor){
        this.doctor=doctor;
    }

    public Date getAppointmentTime(){
        return appointmentTime;
    }
    public void setAppointmentTime(Date appointmentTime){
        this.appointmentTime=appointmentTime;
    }

    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }

    public String getNotes(){
        return notes;
    }
    public void setNotes(String notes){
        this.notes=notes;
    }

}
