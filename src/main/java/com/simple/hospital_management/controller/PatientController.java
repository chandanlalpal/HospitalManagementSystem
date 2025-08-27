package com.simple.hospital_management.controller;

import com.simple.hospital_management.model.Patient;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/patient/apis")
public class PatientController {

    // In-memory database simulation using HashMap
    Map<Integer, Patient> patientMapDb = new HashMap<>();

    // Save a new patient
    @PostMapping("/save")
    //
    public String savePatient(@RequestBody Patient patient) {
        patientMapDb.put(patient.getPatientId(), patient);
        System.out.println("Patient saved: " + patientMapDb);
        return "Patient saved successfully!";
    }

    // Find a patient by ID
    @GetMapping("/find/{id}")
    public Patient getPatientById(@PathVariable int id) {
        return patientMapDb.get(id);
    }

    // Get all patients
    @GetMapping("/findAll")
    public Map<Integer, Patient> getAllPatients() {
        return patientMapDb;
    }

    // Delete a patient by ID
    @DeleteMapping("/delete/{id}")
    public String deletePatientById(@PathVariable int id) {
        patientMapDb.remove(id);
        return "Patient removed successfully!";

    }
}
