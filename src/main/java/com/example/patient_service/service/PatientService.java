package com.example.patient_service.service;

import com.example.patient_service.entity.Patient;
import com.example.patient_service.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    /** ====================== GET METHODS ====================== **/

    @Transactional(readOnly = true)
    public List<Patient> getAll() {
        return patientRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Patient getById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public Patient getByEmail(String email) {
        return patientRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found with email: " + email));
    }

    @Transactional(readOnly = true)
    public List<Patient> getByMaladie(String maladie) {
        return patientRepository.findByMaladieContainingIgnoreCase(maladie);
    }

    @Transactional(readOnly = true)
    public List<Patient> getByAgeRange(Integer minAge, Integer maxAge) {
        return patientRepository.findByAgeBetween(minAge, maxAge);
    }

    /** ====================== CREATE ====================== **/

    @Transactional
    public Patient save(Patient patient) {

        if (patient.getEmail() != null && patientRepository.existsByEmail(patient.getEmail())) {
            throw new RuntimeException("Email already exists: " + patient.getEmail());
        }

        // Initialiser la liste des symptômes si elle est null
        if (patient.getSymptoms() == null) {
            patient.setSymptoms(new java.util.ArrayList<>());
        }

        return patientRepository.save(patient);
    }

    /** ====================== UPDATE ====================== **/

    @Transactional
    public Patient update(Long id, Patient patient) {

        Patient existing = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));

        // Empêcher d’utiliser un email déjà pris par quelqu'un d'autre
        if (patient.getEmail() != null &&
                !patient.getEmail().equals(existing.getEmail()) &&
                patientRepository.existsByEmail(patient.getEmail())) {

            throw new RuntimeException("Email already exists: " + patient.getEmail());
        }

        existing.setFirstName(patient.getFirstName());
        existing.setLastName(patient.getLastName());
        existing.setAge(patient.getAge());
        existing.setPhone(patient.getPhone());
        existing.setEmail(patient.getEmail());
        existing.setMaladie(patient.getMaladie());
        existing.setSymptoms(patient.getSymptoms());

        return patientRepository.save(existing);
    }

    /** ====================== SYMPTOMS ====================== **/

    @Transactional(readOnly = true)
    public List<String> getSymptoms(Long id) {
        return getById(id).getSymptoms();
    }

    @Transactional
    public Patient setSymptoms(Long id, List<String> symptoms) {
        Patient patient = getById(id);
        patient.setSymptoms(symptoms);
        return patientRepository.save(patient);
    }

    @Transactional
    public Patient addSymptom(Long id, String symptom) {
        Patient patient = getById(id);

        if (patient.getSymptoms() == null) {
            patient.setSymptoms(new java.util.ArrayList<>());
        }

        if (!patient.getSymptoms().contains(symptom)) {
            patient.getSymptoms().add(symptom);
        }

        return patientRepository.save(patient);
    }

    @Transactional
    public Patient removeSymptom(Long id, String symptom) {
        Patient patient = getById(id);

        if (patient.getSymptoms() != null) {
            patient.getSymptoms().remove(symptom);
        }

        return patientRepository.save(patient);
    }

    /** ====================== DELETE ====================== **/

    @Transactional
    public void delete(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new RuntimeException("Patient not found with id: " + id);
        }
        patientRepository.deleteById(id);
    }
}
