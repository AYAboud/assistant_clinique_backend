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
    // BASIC CRUD (OBJECT COMPLET)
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
    public Patient update(@PathVariable Long id,
                          @RequestBody Patient patient) {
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
    // IDENTITY
    // --------------------------

    @GetMapping("/{id}/first-name")
    public String getFirstName(@PathVariable Long id) {
        return service.getById(id).getFirstName();
    }

    @PatchMapping("/{id}/first-name")
    public Patient updateFirstName(@PathVariable Long id,
                                   @RequestParam String firstName) {
        Patient p = service.getById(id);
        p.setFirstName(firstName);
        return service.save(p);
    }

    @GetMapping("/{id}/last-name")
    public String getLastName(@PathVariable Long id) {
        return service.getById(id).getLastName();
    }

    @PatchMapping("/{id}/last-name")
    public Patient updateLastName(@PathVariable Long id,
                                  @RequestParam String lastName) {
        Patient p = service.getById(id);
        p.setLastName(lastName);
        return service.save(p);
    }

    @GetMapping("/{id}/age")
    public Integer getAge(@PathVariable Long id) {
        return service.getById(id).getAge();
    }

    @PatchMapping("/{id}/age")
    public Patient updateAge(@PathVariable Long id,
                             @RequestParam Integer age) {
        Patient p = service.getById(id);
        p.setAge(age);
        return service.save(p);
    }

    // --------------------------
    // CONTACT
    // --------------------------

    @GetMapping("/{id}/phone")
    public String getPhone(@PathVariable Long id) {
        return service.getById(id).getPhone();
    }

    @PatchMapping("/{id}/phone")
    public Patient updatePhone(@PathVariable Long id,
                               @RequestParam String phone) {
        Patient p = service.getById(id);
        p.setPhone(phone);
        return service.save(p);
    }

    @GetMapping("/{id}/email")
    public String getEmail(@PathVariable Long id) {
        return service.getById(id).getEmail();
    }

    @PatchMapping("/{id}/email")
    public Patient updateEmail(@PathVariable Long id,
                               @RequestParam String email) {
        Patient p = service.getById(id);
        p.setEmail(email);
        return service.save(p);
    }

    // --------------------------
    // MEDICAL DATA
    // --------------------------

    @GetMapping("/{id}/maladie")
    public String getMaladie(@PathVariable Long id) {
        return service.getById(id).getMaladie();
    }

    @PatchMapping("/{id}/maladie")
    public Patient updateMaladie(@PathVariable Long id,
                                 @RequestParam String maladie) {
        Patient p = service.getById(id);
        p.setMaladie(maladie);
        return service.save(p);
    }

    @GetMapping("/{id}/severity")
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

    @GetMapping("/{id}/duration-days")
    public Integer getDurationDays(@PathVariable Long id) {
        return service.getById(id).getDurationDays();
    }

    @PatchMapping("/{id}/duration-days")
    public Patient updateDurationDays(@PathVariable Long id,
                                      @RequestParam Integer durationDays) {
        Patient p = service.getById(id);
        p.setDurationDays(durationDays);
        return service.save(p);
    }

    @GetMapping("/{id}/hospitalizations")
    public Integer getHospitalizations(@PathVariable Long id) {
        return service.getById(id).getHospitalizationsLastYear();
    }

    @PatchMapping("/{id}/hospitalizations")
    public Patient updateHospitalizations(@PathVariable Long id,
                                          @RequestParam Integer hospitalizationsLastYear) {
        Patient p = service.getById(id);
        p.setHospitalizationsLastYear(hospitalizationsLastYear);
        return service.save(p);
    }

    @GetMapping("/{id}/functional-score")
    public Integer getFunctionalScore(@PathVariable Long id) {
        return service.getById(id).getFunctionalScore();
    }

    @PatchMapping("/{id}/functional-score")
    public Patient updateFunctionalScore(@PathVariable Long id,
                                         @RequestParam Integer functionalScore) {
        Patient p = service.getById(id);
        p.setFunctionalScore(functionalScore);
        return service.save(p);
    }

    @GetMapping("/{id}/bmi")
    public Double getBmi(@PathVariable Long id) {
        return service.getById(id).getBmi();
    }

    @PatchMapping("/{id}/bmi")
    public Patient updateBmi(@PathVariable Long id,
                             @RequestParam Double bmi) {
        Patient p = service.getById(id);
        p.setBmi(bmi);
        return service.save(p);
    }

    // --------------------------
    // SYMPTOMS
    // --------------------------

    @GetMapping("/{id}/symptoms-description")
    public String getSymptomsDescription(@PathVariable Long id) {
        return service.getById(id).getSymptomsDescription();
    }

    @PatchMapping("/{id}/symptoms-description")
    public Patient updateSymptomsDescription(@PathVariable Long id,
                                             @RequestBody String description) {
        Patient p = service.getById(id);
        p.setSymptomsDescription(description);
        return service.save(p);
    }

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
}
