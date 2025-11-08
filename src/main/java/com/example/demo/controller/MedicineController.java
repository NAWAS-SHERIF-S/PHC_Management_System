package com.example.demo.controller;

import com.example.demo.entity.Medicine;
import com.example.demo.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/medicines")
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    @GetMapping
    public String listMedicines(@RequestParam(required = false) String search, Model model) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("medicines", medicineService.searchMedicines(search));
        } else {
            model.addAttribute("medicines", medicineService.getAllMedicines());
        }
        model.addAttribute("search", search);
        model.addAttribute("lowStockMedicines", medicineService.getMedicinesNeedingReorder());
        model.addAttribute("expiredMedicines", medicineService.getExpiredMedicines());
        return "medicines/list";
    }

    @GetMapping("/new")
    public String newMedicine(Model model) {
        model.addAttribute("medicine", new Medicine());
        return "medicines/form";
    }

    @GetMapping("/{id}/edit")
    public String editMedicine(@PathVariable Long id, Model model) {
        Medicine medicine = medicineService.getMedicineById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found"));
        model.addAttribute("medicine", medicine);
        return "medicines/form";
    }

    @PostMapping
    public String saveMedicine(@ModelAttribute Medicine medicine) {
        medicineService.saveMedicine(medicine);
        return "redirect:/medicines";
    }

    @PostMapping("/{id}/delete")
    public String deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return "redirect:/medicines";
    }
}