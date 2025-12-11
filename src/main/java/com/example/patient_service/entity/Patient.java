package com.example.patient_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    // age du patient
    private Integer age;

    private String phone;
    private String email;

    @Column(length = 500)
    private String maladie;

    // Nouveau : sévérité des symptômes (1 à 5)
    private Integer severity;

    // Nouveau : durée des symptômes en jours
    private Integer durationDays;

    // Nouveau : nombre d’hospitalisations l’an dernier
    private Integer hospitalizationsLastYear;

    // Nouveau : score fonctionnel (0 à 100)
    private Integer functionalScore;

    // Nouveau : IMC
    private Double bmi;

    // Description textuelle des symptômes
    @Column(length = 2000)
    private String symptomsDescription;

    // Ancienne liste de symptômes
    @ElementCollection
    @CollectionTable(name = "patient_symptoms", joinColumns = @JoinColumn(name = "patient_id"))
    @Column(name = "symptom")
    private List<String> symptoms = new ArrayList<>();
}
