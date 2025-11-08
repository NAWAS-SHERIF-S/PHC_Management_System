package com.example.demo.config;

import com.example.demo.entity.User;
import com.example.demo.entity.Patient;
import com.example.demo.entity.Doctor;
import com.example.demo.entity.Medicine;
import com.example.demo.service.UserService;
import com.example.demo.service.PatientService;
import com.example.demo.repository.DoctorRepository;
import com.example.demo.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create default users if they don't exist
        if (!userService.existsByUsername("admin")) {
            User admin = new User("admin", "admin123", "System Administrator", "admin@phc.com", User.Role.ADMIN);
            userService.saveUser(admin);
        }

        if (!userService.existsByUsername("doctor1")) {
            User doctor = new User("doctor1", "doctor123", "Dr. John Smith", "doctor@phc.com", User.Role.DOCTOR);
            userService.saveUser(doctor);
        }

        if (!userService.existsByUsername("nurse1")) {
            User nurse = new User("nurse1", "nurse123", "Mary Johnson", "nurse@phc.com", User.Role.NURSE);
            userService.saveUser(nurse);
        }

        if (!userService.existsByUsername("receptionist1")) {
            User receptionist = new User("receptionist1", "receptionist123", "Sarah Wilson", "receptionist@phc.com", User.Role.RECEPTIONIST);
            userService.saveUser(receptionist);
        }

        // Create sample doctors
        if (doctorRepository.count() == 0) {
            Doctor doctor1 = new Doctor();
            doctor1.setFirstName("John");
            doctor1.setLastName("Smith");
            doctor1.setSpecialization("General Medicine");
            doctor1.setPhoneNumber("123-456-7890");
            doctor1.setEmail("dr.smith@phc.com");
            doctor1.setLicenseNumber("MD12345");
            doctor1.setQualification("MBBS, MD");
            doctor1.setExperience(10);
            doctorRepository.save(doctor1);

            Doctor doctor2 = new Doctor();
            doctor2.setFirstName("Emily");
            doctor2.setLastName("Davis");
            doctor2.setSpecialization("Pediatrics");
            doctor2.setPhoneNumber("123-456-7891");
            doctor2.setEmail("dr.davis@phc.com");
            doctor2.setLicenseNumber("MD12346");
            doctor2.setQualification("MBBS, MD Pediatrics");
            doctor2.setExperience(8);
            doctorRepository.save(doctor2);
        }

        // Create sample patients
        if (patientService.getAllPatients().isEmpty()) {
            Patient patient1 = new Patient();
            patient1.setFirstName("Alice");
            patient1.setLastName("Brown");
            patient1.setDateOfBirth(LocalDate.of(1985, 5, 15));
            patient1.setGender(Patient.Gender.FEMALE);
            patient1.setPhoneNumber("555-0101");
            patient1.setEmail("alice.brown@email.com");
            patient1.setAddress("123 Main St, City, State 12345");
            patient1.setEmergencyContact("555-0102");
            patient1.setMedicalHistory("No known allergies. Previous surgery: Appendectomy (2010)");
            patientService.savePatient(patient1);

            Patient patient2 = new Patient();
            patient2.setFirstName("Bob");
            patient2.setLastName("Johnson");
            patient2.setDateOfBirth(LocalDate.of(1978, 12, 3));
            patient2.setGender(Patient.Gender.MALE);
            patient2.setPhoneNumber("555-0201");
            patient2.setEmail("bob.johnson@email.com");
            patient2.setAddress("456 Oak Ave, City, State 12345");
            patient2.setEmergencyContact("555-0202");
            patient2.setMedicalHistory("Diabetic. Allergic to penicillin.");
            patientService.savePatient(patient2);
        }

        // Create sample medicines
        if (medicineRepository.count() == 0) {
            Medicine medicine1 = new Medicine();
            medicine1.setName("Paracetamol");
            medicine1.setManufacturer("PharmaCorp");
            medicine1.setBatchNumber("PC001");
            medicine1.setExpiryDate(LocalDate.of(2025, 12, 31));
            medicine1.setQuantity(100);
            medicine1.setReorderLevel(20);
            medicine1.setPrice(5.50);
            medicine1.setDescription("Pain reliever and fever reducer");
            medicineRepository.save(medicine1);

            Medicine medicine2 = new Medicine();
            medicine2.setName("Amoxicillin");
            medicine2.setManufacturer("AntibioTech");
            medicine2.setBatchNumber("AT002");
            medicine2.setExpiryDate(LocalDate.of(2025, 6, 30));
            medicine2.setQuantity(50);
            medicine2.setReorderLevel(15);
            medicine2.setPrice(12.75);
            medicine2.setDescription("Antibiotic for bacterial infections");
            medicineRepository.save(medicine2);

            Medicine medicine3 = new Medicine();
            medicine3.setName("Ibuprofen");
            medicine3.setManufacturer("PainRelief Inc");
            medicine3.setBatchNumber("PR003");
            medicine3.setExpiryDate(LocalDate.of(2024, 3, 15));
            medicine3.setQuantity(5); // Low stock for demonstration
            medicine3.setReorderLevel(10);
            medicine3.setPrice(8.25);
            medicine3.setDescription("Anti-inflammatory pain reliever");
            medicineRepository.save(medicine3);
        }
    }
}