package com.Bavindu.HealthIDSystem.Controler;


import com.Bavindu.HealthIDSystem.model.Patient;

import  com.Bavindu.HealthIDSystem.repositery.Patientrepositery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private Patientrepositery patientRepository;

    // Create a new patient
    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
        // Save the patient and return with a 201 Created status
        Patient savedPatient = patientRepository.save(patient);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPatient);
    }

    // Get a patient by ID
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatient(@PathVariable Long id) {
        // Check if patient exists
        return patientRepository.findById(id)
                .map(patient -> ResponseEntity.ok(patient)) // If found, return patient with 200 OK
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build()); // Return 404 if not found
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        System.out.println("Update request received for ID: " + id);
        if (patientRepository.existsById(id)) {
            patient.setId(id);
            System.out.println("Patient found. Updating...");
            Patient updatedPatient = patientRepository.save(patient);
            return ResponseEntity.ok(updatedPatient);
        }
        System.out.println("Patient not found with ID: " + id);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }


    // Delete a patient
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        // Check if patient exists, then delete
        if (patientRepository.existsById(id)) {
            patientRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // Return 204 No Content if deleted successfully
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // Return 404 if not found
    }
}
