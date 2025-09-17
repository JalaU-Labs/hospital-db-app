-- -- SQL script to set up the hospital database for the Java application.
-- This script creates the database, tables, users, and a stored procedure -- required for the project.
-- Check if the database exists and drop it if it does
DROP DATABASE IF EXISTS hospital_db;

-- Create the new database
CREATE DATABASE hospital_db CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE hospital_db;

-- Create tables
-- The schema is normalized into separate tables for patients, doctors, appointments, -- and prescriptions to avoid data redundancy and maintain data integrity.
-- Table for Patients
CREATE TABLE patients (
                          patient_id INT AUTO_INCREMENT PRIMARY KEY,
                          first_name VARCHAR(50) NOT NULL,
                          last_name VARCHAR(50) NOT NULL,
                          date_of_birth DATE NOT NULL,
                          gender ENUM('Male', 'Female', 'Other') NOT NULL,
                          phone_number VARCHAR(20),
                          email VARCHAR(100) UNIQUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Table for Doctors
CREATE TABLE doctors (
                         doctor_id INT AUTO_INCREMENT PRIMARY KEY,
                         first_name VARCHAR(50) NOT NULL,
                         last_name VARCHAR(50) NOT NULL,
                         specialty VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Table for Appointments (CitaMedica)
CREATE TABLE appointments (
                              appointment_id INT AUTO_INCREMENT PRIMARY KEY,
                              patient_id INT NOT NULL,
                              doctor_id INT NOT NULL,
                              appointment_datetime DATETIME NOT NULL,
                              reason TEXT,
                              CONSTRAINT fk_patient_id FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE,
                              CONSTRAINT fk_doctor_id FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Table for Prescriptions
CREATE TABLE prescriptions (
                               prescription_id INT AUTO_INCREMENT PRIMARY KEY,
                               patient_id INT NOT NULL,
                               medication VARCHAR(255) NOT NULL,
                               dosage VARCHAR(100),
                               issue_date DATE NOT NULL,
                               CONSTRAINT fk_prescription_patient_id FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Insert sample data
INSERT INTO patients (first_name, last_name, date_of_birth, gender, phone_number, email) VALUES
                                                                                             ('John', 'Doe', '1990-05-15', 'Male', '123-456-7890', 'john.doe@example.com'),
                                                                                             ('Jane', 'Smith', '2005-02-20', 'Female', '987-654-3210', 'jane.smith@example.com');

INSERT INTO doctors (first_name, last_name, specialty) VALUES
                                                           ('Dr. Michael', 'Brown', 'Cardiology'),
                                                           ('Dr. Emily', 'White', 'Dermatology');

INSERT INTO appointments (patient_id, doctor_id, appointment_datetime, reason) VALUES
                                                                                   (1, 1, '2025-09-17 10:00:00', 'Routine check-up'),
                                                                                   (2, 2, '2025-09-18 11:30:00', 'Skin rash');

INSERT INTO prescriptions (patient_id, medication, dosage, issue_date) VALUES
                                                                           (1, 'Aspirin', '100mg daily', '2025-09-17'),
                                                                           (1, 'Simvastatin', '20mg daily', '2025-09-17'),
                                                                           (2, 'Hydrocortisone cream', 'Apply twice daily', '2025-09-18');

-- -- Stored Procedure
-- This procedure counts the number of prescriptions for a patient -- if the patient is 18 years of age or older.
DELIMITER $$
CREATE PROCEDURE get_prescriptions_for_adult_patients(IN p_patient_id INT, OUT p_prescription_count INT)
BEGIN
DECLARE patient_age INT;
SELECT TIMESTAMPDIFF(YEAR, date_of_birth, CURDATE()) INTO patient_age
FROM patients WHERE patient_id = p_patient_id;

IF patient_age >= 18 THEN
SELECT COUNT(*) INTO p_prescription_count
FROM prescriptions WHERE patient_id = p_patient_id;
ELSE
    SET p_prescription_count = 0;
END IF;

END$$
DELIMITER ;

-- -- Database Users
-- Create users with specific permissions for the application.
-- Check and drop user if exists
DROP USER IF EXISTS 'app_user'@'%';

-- Create the user 'app_user' with password 'JalaULabs123'
-- The '%' host allows connections from any host, which is necessary when running
-- the app in a container or a different machine.
CREATE USER 'app_user'@'%' IDENTIFIED BY 'JalaULabs123';

-- Grant privileges to the user
GRANT SELECT, INSERT, UPDATE, DELETE ON hospital_db.* TO 'app_user'@'%';
GRANT EXECUTE ON PROCEDURE hospital_db.get_prescriptions_for_adult_patients TO 'app_user'@'%';
FLUSH PRIVILEGES;