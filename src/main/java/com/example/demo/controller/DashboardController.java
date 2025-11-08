package com.example.demo.controller;

import com.example.demo.service.PatientService;
import com.example.demo.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        String role = authentication.getAuthorities().iterator().next().getAuthority();
        
        model.addAttribute("todayPatients", patientService.getTodayRegistrations());
        model.addAttribute("todayAppointments", appointmentService.getTodayAppointments());
        model.addAttribute("userRole", role);
        
        return "dashboard/index";
    }
}