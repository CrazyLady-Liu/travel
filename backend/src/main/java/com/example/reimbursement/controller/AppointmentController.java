package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.Appointment;
import com.example.reimbursement.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/my")
    public Result<List<Appointment>> getMyAppointments(@RequestAttribute("userId") Long userId) {
        return Result.success(appointmentService.getAppointmentsByUserId(userId));
    }

    @GetMapping
    public Result<List<Appointment>> getAllAppointments(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long doctorId,
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return Result.success(appointmentService.getAppointmentsByFilters(userId, doctorId, departmentId, status, startDate, endDate));
    }

    @GetMapping("/{id}")
    public Result<Appointment> getAppointmentById(@PathVariable Long id) {
        return Result.success(appointmentService.getAppointmentById(id));
    }

    @PostMapping
    public Result<Appointment> createAppointment(@RequestAttribute("userId") Long userId, @RequestBody Appointment appointment) {
        appointment.setUserId(userId);
        return Result.success(appointmentService.createAppointment(appointment));
    }

    @PutMapping("/{id}/cancel")
    public Result<Appointment> cancelAppointment(@PathVariable Long id) {
        return Result.success(appointmentService.cancelAppointment(id));
    }

    @PutMapping("/{id}/status")
    public Result<Appointment> updateAppointmentStatus(@PathVariable Long id, @RequestBody Map<String, String> params) {
        String status = params.get("status");
        return Result.success(appointmentService.updateAppointmentStatus(id, status));
    }

    @PutMapping("/{id}/remark")
    public Result<Appointment> updateAppointmentRemark(@PathVariable Long id, @RequestBody Map<String, String> params) {
        String remark = params.get("remark");
        return Result.success(appointmentService.updateAppointmentRemark(id, remark));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return Result.success(null);
    }
}
