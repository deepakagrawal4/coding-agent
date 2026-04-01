package com.cts.digital.microservice.service;

import com.cts.digital.microservice.model.Patient;
import com.cts.digital.microservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientRegistrationService {

    private final PatientRepository repository;

    public PatientRegistrationService(PatientRepository repository) {
        this.repository = repository;
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        return repository.findById(id);
    }

    public Patient createPatient(Patient patient) {
        return repository.save(patient);
    }

    public Optional<Patient> updatePatient(Long id, Patient updatedPatient) {
        return repository.findById(id).map(existingPatient -> {
            existingPatient.setName(updatedPatient.getName());
            existingPatient.setEmail(updatedPatient.getEmail());
            existingPatient.setDateOfBirth(updatedPatient.getDateOfBirth());
            existingPatient.setImmunizationStatus(updatedPatient.getImmunizationStatus());
            return repository.save(existingPatient);
        });
    }

    public boolean deletePatient(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}