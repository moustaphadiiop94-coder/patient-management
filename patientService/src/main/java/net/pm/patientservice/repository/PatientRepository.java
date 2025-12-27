package net.pm.patientservice.repository;

import net.pm.patientservice.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    boolean existsByEmail(String email);
    // regarde si email exist sauf pour element courant
    boolean existsByEmailAndIdNot(String email, UUID id);
}
