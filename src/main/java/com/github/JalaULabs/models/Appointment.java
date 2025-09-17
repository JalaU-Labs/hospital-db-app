package com.github.JalaULabs.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Represents an Appointment entity.
 * This is a POJO (Plain Old Java Object) or model class.
 * Using Lombok for boilerplate code reduction (getters, setters, etc.).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    private int appointmentId;
    private int patientId;
    private int doctorId;
    private LocalDateTime appointmentDateTime;
    private String reason;

    // Constructor for creating a new appointment without an ID (before saving to DB)
    public Appointment(int patientId, int doctorId, LocalDateTime appointmentDateTime, String reason) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDateTime = appointmentDateTime;
        this.reason = reason;
    }
}
