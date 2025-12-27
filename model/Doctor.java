package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Doctor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorId;
    private String name;
    private String specialization;
    private String contactNumber;
    private String email;
    private String phone;
    private int roomNumber;

    public Doctor(){}
    

    
    public Doctor(Long id,String name, String specialization, String contactNumber,String email,String phone,int roomNumber) {
        this.doctorId = id;
        this.name = name;
        this.specialization = specialization;
        this.contactNumber = contactNumber;
        this.email = email;
        this.phone = phone;
        this.roomNumber = roomNumber;
    }

        public Long getId(){
            return doctorId;
        }

    public void setId(Long id){
        this.doctorId = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }
    
    public String getSpecialization(){
        return specialization;
    }

    public void setSpecialization(String specialization){
        this.specialization=specialization;
    }
    
    public String getContactNumber(){
        return contactNumber;
    }

    public void setContactNumber(String contactNumber){
        this.contactNumber=contactNumber;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getPhone() {
        return phone;
    }


    public void setPhone(String phone) {
        this.phone = phone;
    }


    public int getRoomNumber() {
        return roomNumber;
    }


    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    
}
