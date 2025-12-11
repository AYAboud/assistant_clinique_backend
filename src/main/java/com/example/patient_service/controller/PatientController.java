package com.example.patient_service.controller;

import com.example.patient_service.entity.Patient;
import com.example.patient_service.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/patients")
public class PatientController {

    private final PatientService service;

    // --------------------------
    // BASIC CRUD
    // --------------------------

    @GetMapping
    public List<Patient> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Patient getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Patient save(@RequestBody Patient patient) {
        return service.save(patient);
    }

    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @RequestBody Patient patient) {
        return service.update(id, patient);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // --------------------------
    // SEARCH ENDPOINTS
    // --------------------------

    @GetMapping("/email/{email}")
    public Patient getByEmail(@PathVariable String email) {
        return service.getByEmail(email);
    }

    @GetMapping("/maladie/{maladie}")
    public List<Patient> getByMaladie(@PathVariable String maladie) {
        return service.getByMaladie(maladie);
    }

    @GetMapping("/age-range")
    public List<Patient> getByAgeRange(@RequestParam Integer minAge,
                                       @RequestParam Integer maxAge) {
        return service.getByAgeRange(minAge, maxAge);
    }

    // --------------------------
    // SYMPTOMS HANDLING
    // --------------------------

    @GetMapping("/{id}/symptoms")
    public List<String> getSymptoms(@PathVariable Long id) {
        return service.getSymptoms(id);
    }

    @PutMapping("/{id}/symptoms")
    public Patient setSymptoms(@PathVariable Long id,
                               @RequestBody List<String> symptoms) {
        return service.setSymptoms(id, symptoms);
    }

    @PatchMapping("/{id}/symptoms")
    public Patient addSymptom(@PathVariable Long id,
                              @RequestParam String symptom) {
        return service.addSymptom(id, symptom);
    }

    @DeleteMapping("/{id}/symptoms")
    public Patient removeSymptom(@PathVariable Long id,
                                 @RequestParam String symptom) {
        return service.removeSymptom(id, symptom);
    }

    // --------------------------
    // NEW FIELDS ENDPOINTS
    // --------------------------

    @GetMapping("/{id}/risk")
    public Integer getSeverity(@PathVariable Long id) {
        return service.getById(id).getSeverity();
    }

    @PatchMapping("/{id}/severity")
    public Patient updateSeverity(@PathVariable Long id,
                                  @RequestParam Integer severity) {
        Patient p = service.getById(id);
        p.setSeverity(severity);
        return service.save(p);
    }
}
