package com.example.demo.repository;

import com.example.demo.entity.Appointment;
import com.example.demo.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDoctorAndAppointmentDateBetween(Doctor doctor, LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT COUNT(a) FROM Appointment a WHERE CAST(a.appointmentDate AS date) = CURRENT_DATE")
    Long countTodayAppointments();
    
    List<Appointment> findByAppointmentDateBetweenOrderByAppointmentDate(LocalDateTime start, LocalDateTime end);
}