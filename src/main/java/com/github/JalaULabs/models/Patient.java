package com.github.JalaULabs.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a Patient entity.
 * This is a POJO (Plain Old Java Object) or model class.
 * Using Lombok for boilerplate code reduction (getters, setters, etc.).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    private int patientId;
    private String firstName;
    private String lastName;
    private String dateOfBirth; // Storing as String for simplicity, can be java.time.LocalDate
    private String gender;
    private String phoneNumber;
    private String email;

    public Patient(int patientId) {
        this.patientId = patientId;
    }
}
