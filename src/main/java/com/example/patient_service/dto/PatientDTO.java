package com.example.patient_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDTO {

    private Long id;

    private String firstName;
    private String lastName;

    private Integer age;

    private String phone;
    private String email;

    private String maladie;

    // New fields
    private Integer severity;                 // 1 à 5
    private Integer durationDays;             // nombre de jours
    private Integer hospitalizationsLastYear; // nb hospitalisations
    private Integer functionalScore;          // 0–100
    private Double bmi;                       // IMC
    private String symptomsDescription;       // texte libre

    private List<String> symptoms = new ArrayList<>();
}
