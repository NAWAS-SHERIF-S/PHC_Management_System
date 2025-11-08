package com.example.demo.controller;

import com.example.demo.entity.MedicalRecord;
import com.example.demo.repository.MedicalRecordRepository;
import com.example.demo.service.PatientService;
import com.example.demo.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/medical-records")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public String listMedicalRecords(Model model) {
        model.addAttribute("medicalRecords", medicalRecordRepository.findAll());
        return "medical-records/list";
    }

    @GetMapping("/new")
    public String newMedicalRecord(Model model) {
        model.addAttribute("medicalRecord", new MedicalRecord());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "medical-records/form";
    }

    @GetMapping("/{id}")
    public String viewMedicalRecord(@PathVariable Long id, Model model) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medical record not found"));
        model.addAttribute("medicalRecord", medicalRecord);
        return "medical-records/view";
    }

    @GetMapping("/{id}/edit")
    public String editMedicalRecord(@PathVariable Long id, Model model) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medical record not found"));
        model.addAttribute("medicalRecord", medicalRecord);
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "medical-records/form";
    }

    @PostMapping
    public String saveMedicalRecord(@ModelAttribute MedicalRecord medicalRecord) {
        medicalRecordRepository.save(medicalRecord);
        return "redirect:/medical-records";
    }

    @PostMapping("/{id}/delete")
    public String deleteMedicalRecord(@PathVariable Long id) {
        medicalRecordRepository.deleteById(id);
        return "redirect:/medical-records";
    }
}