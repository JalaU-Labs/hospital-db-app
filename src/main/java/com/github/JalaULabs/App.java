package com.github.JalaULabs;

import com.github.JalaULabs.dao.AppointmentDAO;
import com.github.JalaULabs.models.Appointment;
import com.github.JalaULabs.models.Patient;
import java.sql.SQLException;
import java.time.LocalDateTime;

/**
 * Main application class to demonstrate JDBC connectivity and CRUD operations.
 */
public class App {

    public static void main(String[] args) {
        App app = new App();
        app.runDemo();
    }

    /**
     * Runs a demonstration of all database operations.
     */
    public void runDemo() {
        AppointmentDAO appointmentDAO = new AppointmentDAO();

        try {
            System.out.println("--- DEMONSTRATING CRUD OPERATIONS ON APPOINTMENTS ---");

            // 1. CREATE Operation
            System.out.println("\nCreating a new appointment...");
            Patient patient = new Patient(1); // Assuming patient with ID 1 exists
            Appointment newAppointment = new Appointment(patient.getPatientId(), 2, LocalDateTime.now(), "Follow-up for check-up");
            int newAppointmentId = appointmentDAO.createAppointment(newAppointment);
            if (newAppointmentId != -1) {
                System.out.println("New appointment created with ID: " + newAppointmentId);
            }

            // 2. READ Operation
            System.out.println("\nReading appointment with ID: " + newAppointmentId);
            Appointment retrievedAppointment = appointmentDAO.getAppointmentById(newAppointmentId);
            if (retrievedAppointment != null) {
                System.out.println("Retrieved Appointment: " + retrievedAppointment);
            } else {
                System.out.println("Appointment not found.");
            }

            // 3. UPDATE Operation
            System.out.println("\nUpdating appointment with ID: " + newAppointmentId);
            retrievedAppointment.setReason("Annual check-up for patient");
            boolean isUpdated = appointmentDAO.updateAppointment(retrievedAppointment);
            if (isUpdated) {
                System.out.println("Appointment updated successfully.");
                System.out.println("Updated Appointment: " + appointmentDAO.getAppointmentById(newAppointmentId));
            } else {
                System.out.println("Failed to update appointment.");
            }

            // 4. DELETE Operation
            System.out.println("\nDeleting appointment with ID: " + newAppointmentId);
            boolean isDeleted = appointmentDAO.deleteAppointment(newAppointmentId);
            if (isDeleted) {
                System.out.println("Appointment deleted successfully.");
            } else {
                System.out.println("Failed to delete appointment.");
            }

            // 5. Calling a Stored Procedure
            System.out.println("\n--- DEMONSTRATING STORED PROCEDURE CALL ---");
            int patientId = 1; // Patient over 18
            int prescriptionCount = appointmentDAO.getPrescriptionCountForAdult(patientId);
            System.out.println("Number of prescriptions for patient with ID " + patientId + ": " + prescriptionCount);

            int minorPatientId = 2; // Patient under 18
            prescriptionCount = appointmentDAO.getPrescriptionCountForAdult(minorPatientId);
            System.out.println("Number of prescriptions for patient with ID " + minorPatientId + ": " + prescriptionCount);


        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // No need to close the connection here, as it's managed by the Singleton pattern and closes on program exit.
            // In a real application, you might use a connection pool and close connections after each operation.
        }
    }
}
