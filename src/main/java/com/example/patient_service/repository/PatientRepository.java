package com.example.patient_service.repository;

import com.example.patient_service.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // -------------------------------
    // BASIC SEARCH
    // -------------------------------

    Optional<Patient> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Patient> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName
    );

    List<Patient> findByAgeBetween(Integer minAge, Integer maxAge);

    List<Patient> findByMaladieContainingIgnoreCase(String maladie);

    // -------------------------------
    // SYMPTOMS SEARCH
    // -------------------------------

    @Query("SELECT p FROM Patient p JOIN p.symptoms s WHERE LOWER(s) = LOWER(:symptom)")
    List<Patient> findBySymptom(@Param("symptom") String symptom);

    @Query("SELECT p FROM Patient p WHERE SIZE(p.symptoms) > 0")
    List<Patient> findPatientsWithSymptoms();

    // -------------------------------
    // ADVANCED FIELD SEARCH
    // -------------------------------

    @Query("SELECT p FROM Patient p WHERE p.severity = :severity")
    List<Patient> findBySeverity(@Param("severity") Integer severity);

    @Query("SELECT p FROM Patient p WHERE p.severity BETWEEN :min AND :max")
    List<Patient> findBySeverityRange(
            @Param("min") Integer min,
            @Param("max") Integer max
    );

    @Query("SELECT p FROM Patient p WHERE p.durationDays >= :days")
    List<Patient> findByDurationGreaterThan(@Param("days") Integer days);

    @Query("SELECT p FROM Patient p WHERE p.hospitalizationsLastYear > 0")
    List<Patient> findPatientsWithHospitalizations();

    @Query("SELECT p FROM Patient p WHERE p.functionalScore <= :maxScore")
    List<Patient> findByFunctionalScoreBelow(@Param("maxScore") Integer maxScore);

    @Query("SELECT p FROM Patient p WHERE p.bmi BETWEEN :min AND :max")
    List<Patient> findByBmiRange(
            @Param("min") Double min,
            @Param("max") Double max
    );

    // -------------------------------
    // TEXTUAL SYMPTOMS SEARCH
    // -------------------------------

    @Query("SELECT p FROM Patient p WHERE LOWER(p.symptomsDescription) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Patient> searchBySymptomsDescription(@Param("keyword") String keyword);

    // -------------------------------
    // MALADIE
    // -------------------------------

    @Query("SELECT p FROM Patient p WHERE p.maladie IS NOT NULL AND p.maladie <> ''")
    List<Patient> findPatientsWithMaladie();
}
