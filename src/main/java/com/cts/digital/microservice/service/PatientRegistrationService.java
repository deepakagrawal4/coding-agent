package com.cts.digital.microservice.service;

import com.cts.digital.microservice.model.Patient;
import com.cts.digital.microservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientRegistrationService {

    private final PatientRepository patientRepository;

    public PatientRegistrationService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return patientRepository.findById(id);
    }

    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public Optional<Patient> updatePatient(Long id, Patient updatedPatient) {
        if (id == null) {
            return Optional.empty();
        }
        return patientRepository.findById(id).map(existingPatient -> {
            existingPatient.setName(updatedPatient.getName());
            existingPatient.setEmail(updatedPatient.getEmail());
            existingPatient.setDateOfBirth(updatedPatient.getDateOfBirth());
            existingPatient.setImmunizationStatus(updatedPatient.getImmunizationStatus());
            return patientRepository.save(existingPatient);
        });
    }

    public boolean deletePatient(Long id) {
        if (id == null) {
            return false;
        }
        if (patientRepository.existsById(id)) {
            patientRepository.deleteById(id);
            return true;
        }
        return false;
    }
}