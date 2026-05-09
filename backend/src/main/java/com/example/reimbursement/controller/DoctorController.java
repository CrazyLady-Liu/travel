package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.Doctor;
import com.example.reimbursement.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public Result<List<Doctor>> getAllDoctors() {
        return Result.success(doctorService.getAllDoctors());
    }

    @GetMapping("/department/{departmentId}")
    public Result<List<Doctor>> getDoctorsByDepartmentId(@PathVariable Long departmentId) {
        return Result.success(doctorService.getDoctorsByDepartmentId(departmentId));
    }

    @GetMapping("/{id}")
    public Result<Doctor> getDoctorById(@PathVariable Long id) {
        return Result.success(doctorService.getDoctorById(id));
    }

    @PostMapping
    public Result<Doctor> createDoctor(@RequestBody Doctor doctor) {
        return Result.success(doctorService.createDoctor(doctor));
    }

    @PutMapping("/{id}")
    public Result<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        doctor.setId(id);
        return Result.success(doctorService.updateDoctor(doctor));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return Result.success(null);
    }
}
