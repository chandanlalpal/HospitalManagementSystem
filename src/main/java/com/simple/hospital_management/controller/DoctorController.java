package com.simple.hospital_management.controller;

import com.simple.hospital_management.model.Doctor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/doctor/apis")
public class DoctorController {

    //Hashmap-- type of framework store value key and value pair -in memory

    Map<Integer, Doctor>doctorMapDb=new HashMap<>();

    //1->{1,ajay,ajay123@gmail.com,cardiologist,male};
    //2->{1,Himanshu,Himanshu123@gmail.com,Brainphsycholgist,male};
    //3->{1,Rahul,Rahul123@gmail.com,Dentist,male};
    @PostMapping("/save")
    public String  saveDoctor(@RequestBody Doctor doctor){//complete class as a input
        doctorMapDb.put(doctor.getId(),doctor);
        System.out.println("doctor saved: "+doctorMapDb);
        return "Doctor saved successfuly!";

    }
//@PathVariable- it takes the input in the url path ans endpoint
    @GetMapping("/find/{id}")
    public Doctor  getDoctorById( @PathVariable int id){
        Doctor doctor=doctorMapDb.get(id);
       return doctor;
    }

    @GetMapping("/findAll")
    public Map<Integer,Doctor> getAllDoctors(){
        return doctorMapDb;
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDoctorById(@PathVariable int id){

        doctorMapDb.remove(id);
        return "doctor removed successfully!";

    }





}
