-- Primary Health Centre Management System Database Schema

CREATE DATABASE IF NOT EXISTS phc_management;
USE phc_management;

-- Users table for authentication
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    role ENUM('ADMIN', 'DOCTOR', 'NURSE', 'RECEPTIONIST') NOT NULL,
    enabled BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Patients table
CREATE TABLE patients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE,
    gender ENUM('MALE', 'FEMALE', 'OTHER'),
    phone_number VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    address TEXT NOT NULL,
    emergency_contact VARCHAR(20),
    medical_history TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Doctors table
CREATE TABLE doctors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    license_number VARCHAR(50) NOT NULL,
    qualification VARCHAR(200),
    experience INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Appointments table
CREATE TABLE appointments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    doctor_id BIGINT NOT NULL,
    appointment_date TIMESTAMP NOT NULL,
    status ENUM('SCHEDULED', 'COMPLETED', 'CANCELLED', 'NO_SHOW') DEFAULT 'SCHEDULED',
    reason VARCHAR(255),
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
);

-- Medical Records table
CREATE TABLE medical_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    doctor_id BIGINT NOT NULL,
    diagnosis TEXT,
    prescription TEXT,
    treatment_notes TEXT,
    symptoms VARCHAR(500),
    vital_signs VARCHAR(200),
    visit_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
);

-- Medicines table for pharmacy inventory
CREATE TABLE medicines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    manufacturer VARCHAR(100),
    batch_number VARCHAR(50),
    expiry_date DATE,
    quantity INT DEFAULT 0,
    reorder_level INT DEFAULT 10,
    price DECIMAL(10,2),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for better performance
CREATE INDEX idx_patients_name ON patients(first_name, last_name);
CREATE INDEX idx_appointments_date ON appointments(appointment_date);
CREATE INDEX idx_appointments_doctor ON appointments(doctor_id);
CREATE INDEX idx_appointments_patient ON appointments(patient_id);
CREATE INDEX idx_medical_records_patient ON medical_records(patient_id);
CREATE INDEX idx_medical_records_visit_date ON medical_records(visit_date);
CREATE INDEX idx_medicines_name ON medicines(name);
CREATE INDEX idx_medicines_expiry ON medicines(expiry_date);

-- Sample data insertion
INSERT INTO users (username, password, full_name, email, role) VALUES
('admin', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'System Administrator', 'admin@phc.com', 'ADMIN'),
('doctor1', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Dr. John Smith', 'doctor@phc.com', 'DOCTOR'),
('nurse1', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Mary Johnson', 'nurse@phc.com', 'NURSE'),
('receptionist1', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Sarah Wilson', 'receptionist@phc.com', 'RECEPTIONIST');

INSERT INTO doctors (first_name, last_name, specialization, phone_number, email, license_number, qualification, experience) VALUES
('John', 'Smith', 'General Medicine', '123-456-7890', 'dr.smith@phc.com', 'MD12345', 'MBBS, MD', 10),
('Emily', 'Davis', 'Pediatrics', '123-456-7891', 'dr.davis@phc.com', 'MD12346', 'MBBS, MD Pediatrics', 8),
('Michael', 'Brown', 'Cardiology', '123-456-7892', 'dr.brown@phc.com', 'MD12347', 'MBBS, DM Cardiology', 15);

INSERT INTO patients (first_name, last_name, date_of_birth, gender, phone_number, email, address, emergency_contact, medical_history) VALUES
('Alice', 'Brown', '1985-05-15', 'FEMALE', '555-0101', 'alice.brown@email.com', '123 Main St, City, State 12345', '555-0102', 'No known allergies. Previous surgery: Appendectomy (2010)'),
('Bob', 'Johnson', '1978-12-03', 'MALE', '555-0201', 'bob.johnson@email.com', '456 Oak Ave, City, State 12345', '555-0202', 'Diabetic. Allergic to penicillin.'),
('Carol', 'Wilson', '1992-08-22', 'FEMALE', '555-0301', 'carol.wilson@email.com', '789 Pine Rd, City, State 12345', '555-0302', 'Hypertension. Regular medication required.');

INSERT INTO medicines (name, manufacturer, batch_number, expiry_date, quantity, reorder_level, price, description) VALUES
('Paracetamol', 'PharmaCorp', 'PC001', '2025-12-31', 100, 20, 5.50, 'Pain reliever and fever reducer'),
('Amoxicillin', 'AntibioTech', 'AT002', '2025-06-30', 50, 15, 12.75, 'Antibiotic for bacterial infections'),
('Ibuprofen', 'PainRelief Inc', 'PR003', '2024-03-15', 5, 10, 8.25, 'Anti-inflammatory pain reliever'),
('Metformin', 'DiabetesCare', 'DC004', '2025-09-30', 75, 25, 15.00, 'Diabetes medication'),
('Lisinopril', 'HeartMeds', 'HM005', '2025-11-15', 40, 12, 18.50, 'Blood pressure medication');