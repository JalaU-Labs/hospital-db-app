package com.github.JalaULabs.dao;

import com.github.JalaULabs.config.DBConnection;
import com.github.JalaULabs.models.Appointment;

import java.sql.*;
import java.time.LocalDateTime;

/**
 * Data Access Object (DAO) for the Appointment entity.
 * This class encapsulates all database-related operations for appointments.
 */
public class AppointmentDAO {

    private Connection connection;

    /**
     * Constructor initializes the DAO with a database connection.
     */
    public AppointmentDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    /**
     * Inserts a new appointment into the database.
     *
     * @param appointment The Appointment object to insert.
     * @return The ID of the newly created appointment, or -1 if an error occurred.
     * @throws SQLException If a database access error occurs.
     */
    public int createAppointment(Appointment appointment) throws SQLException {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_datetime, reason) VALUES (?, ?, ?, ?)";
        int generatedId = -1;

        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, appointment.getPatientId());
            statement.setInt(2, appointment.getDoctorId());
            statement.setTimestamp(3, Timestamp.valueOf(appointment.getAppointmentDateTime()));
            statement.setString(4, appointment.getReason());
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet rs = statement.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedId = rs.getInt(1);
                    }
                }
            }
        }
        return generatedId;
    }

    /**
     * Retrieves an appointment by its ID.
     *
     * @param appointmentId The ID of the appointment to retrieve.
     * @return The Appointment object, or null if not found.
     * @throws SQLException If a database access error occurs.
     */
    public Appointment getAppointmentById(int appointmentId) throws SQLException {
        String sql = "SELECT * FROM appointments WHERE appointment_id = ?";
        Appointment appointment = null;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, appointmentId);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    appointment = new Appointment(
                            rs.getInt("appointment_id"),
                            rs.getInt("patient_id"),
                            rs.getInt("doctor_id"),
                            rs.getTimestamp("appointment_datetime").toLocalDateTime(),
                            rs.getString("reason")
                    );
                }
            }
        }
        return appointment;
    }

    /**
     * Updates an existing appointment.
     *
     * @param appointment The Appointment object with updated data.
     * @return true if the update was successful, false otherwise.
     * @throws SQLException If a database access error occurs.
     */
    public boolean updateAppointment(Appointment appointment) throws SQLException {
        String sql = "UPDATE appointments SET patient_id = ?, doctor_id = ?, appointment_datetime = ?, reason = ? WHERE appointment_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, appointment.getPatientId());
            statement.setInt(2, appointment.getDoctorId());
            statement.setTimestamp(3, Timestamp.valueOf(appointment.getAppointmentDateTime()));
            statement.setString(4, appointment.getReason());
            statement.setInt(5, appointment.getAppointmentId());
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Deletes an appointment by its ID.
     *
     * @param appointmentId The ID of the appointment to delete.
     * @return true if the deletion was successful, false otherwise.
     * @throws SQLException If a database access error occurs.
     */
    public boolean deleteAppointment(int appointmentId) throws SQLException {
        String sql = "DELETE FROM appointments WHERE appointment_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, appointmentId);
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Calls a stored procedure to get the number of prescriptions for an adult patient.
     *
     * @param patientId The ID of the patient.
     * @return The number of prescriptions, or 0 if the patient is under 18 or no prescriptions are found.
     * @throws SQLException If a database access error occurs.
     */
    public int getPrescriptionCountForAdult(int patientId) throws SQLException {
        String sql = "{CALL get_prescriptions_for_adult_patients(?, ?)}";
        int prescriptionCount = 0;

        try (CallableStatement statement = connection.prepareCall(sql)) {
            statement.setInt(1, patientId);
            statement.registerOutParameter(2, Types.INTEGER);
            statement.execute();
            prescriptionCount = statement.getInt(2);
        }
        return prescriptionCount;
    }
}
