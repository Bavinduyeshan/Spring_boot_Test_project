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

    // Update an existing patient
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        // Check if patient exists, then update
        if (patientRepository.existsById(id)) {
            patient.setId(id);
            Patient updatedPatient = patientRepository.save(patient);
            return ResponseEntity.ok(updatedPatient); // Return 200 OK with updated patient
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // Return 404 if not found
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
