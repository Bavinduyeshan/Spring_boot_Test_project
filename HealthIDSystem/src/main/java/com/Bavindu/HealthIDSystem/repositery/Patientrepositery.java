package com.Bavindu.HealthIDSystem.repositery;

import com.Bavindu.HealthIDSystem.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Patientrepositery extends JpaRepository<Patient, Long> {
}
