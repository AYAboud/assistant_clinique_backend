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

    // ===============================
    // BASIC SEARCH
    // ===============================

    Optional<Patient> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Patient> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName,
            String lastName
    );

    List<Patient> findByAgeBetween(Integer minAge, Integer maxAge);

    List<Patient> findByMaladieContainingIgnoreCase(String maladie);

    // ===============================
    // IDENTITY / CONTACT
    // ===============================

    List<Patient> findByFirstNameContainingIgnoreCase(String firstName);

    List<Patient> findByLastNameContainingIgnoreCase(String lastName);

    List<Patient> findByPhoneContaining(String phone);

    // ===============================
    // SYMPTOMS (LIST)
    // ===============================

    @Query("SELECT DISTINCT p FROM Patient p JOIN p.symptoms s WHERE LOWER(s) = LOWER(:symptom)")
    List<Patient> findBySymptom(@Param("symptom") String symptom);

    @Query("SELECT p FROM Patient p WHERE SIZE(p.symptoms) > 0")
    List<Patient> findPatientsWithSymptoms();

    // ===============================
    // MEDICAL FIELDS
    // ===============================

    List<Patient> findBySeverity(Integer severity);

    List<Patient> findBySeverityBetween(Integer min, Integer max);

    List<Patient> findByDurationDaysGreaterThanEqual(Integer days);

    List<Patient> findByHospitalizationsLastYearGreaterThan(Integer count);

    List<Patient> findByFunctionalScoreLessThanEqual(Integer maxScore);

    List<Patient> findByFunctionalScoreBetween(Integer min, Integer max);

    List<Patient> findByBmiBetween(Double min, Double max);

    // ===============================
    // TEXTUAL SYMPTOMS DESCRIPTION
    // ===============================

    @Query("""
           SELECT p
           FROM Patient p
           WHERE LOWER(p.symptomsDescription)
           LIKE LOWER(CONCAT('%', :keyword, '%'))
           """)
    List<Patient> searchBySymptomsDescription(@Param("keyword") String keyword);

    // ===============================
    // MALADIE
    // ===============================

    @Query("""
           SELECT p
           FROM Patient p
           WHERE p.maladie IS NOT NULL
             AND p.maladie <> ''
           """)
    List<Patient> findPatientsWithMaladie();

    // ===============================
    // COMBINED / ADVANCED SEARCH
    // ===============================

    @Query("""
           SELECT p FROM Patient p
           WHERE (:severity IS NULL OR p.severity = :severity)
             AND (:minAge IS NULL OR p.age >= :minAge)
             AND (:maxAge IS NULL OR p.age <= :maxAge)
             AND (:maladie IS NULL OR LOWER(p.maladie) LIKE LOWER(CONCAT('%', :maladie, '%')))
           """)
    List<Patient> advancedSearch(
            @Param("severity") Integer severity,
            @Param("minAge") Integer minAge,
            @Param("maxAge") Integer maxAge,
            @Param("maladie") String maladie
    );
}
