package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.DoctorSchedule;
import com.example.reimbursement.service.DoctorScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/schedule")
public class DoctorScheduleController {
    @Autowired
    private DoctorScheduleService doctorScheduleService;

    @GetMapping("/doctor/{doctorId}")
    public Result<List<DoctorSchedule>> getSchedulesByDoctorId(@PathVariable Long doctorId) {
        return Result.success(doctorScheduleService.getSchedulesByDoctorId(doctorId));
    }

    @GetMapping("/range")
    public Result<List<DoctorSchedule>> getSchedulesByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return Result.success(doctorScheduleService.getSchedulesByDateRange(startDate, endDate));
    }

    @GetMapping("/{id}")
    public Result<DoctorSchedule> getScheduleById(@PathVariable Long id) {
        return Result.success(doctorScheduleService.getScheduleById(id));
    }

    @PostMapping
    public Result<DoctorSchedule> createSchedule(@RequestBody DoctorSchedule schedule) {
        return Result.success(doctorScheduleService.createSchedule(schedule));
    }

    @PutMapping("/{id}")
    public Result<DoctorSchedule> updateSchedule(@PathVariable Long id, @RequestBody DoctorSchedule schedule) {
        schedule.setId(id);
        return Result.success(doctorScheduleService.updateSchedule(schedule));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteSchedule(@PathVariable Long id) {
        doctorScheduleService.deleteSchedule(id);
        return Result.success(null);
    }
}
