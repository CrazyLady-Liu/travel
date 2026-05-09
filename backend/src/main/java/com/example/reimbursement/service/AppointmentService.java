package com.example.reimbursement.service;

import com.example.reimbursement.entity.Appointment;
import com.example.reimbursement.entity.DoctorSchedule;
import com.example.reimbursement.mapper.AppointmentMapper;
import com.example.reimbursement.mapper.DoctorScheduleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private DoctorScheduleMapper doctorScheduleMapper;

    public List<Appointment> getAppointmentsByUserId(Long userId) {
        return appointmentMapper.findByUserId(userId);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentMapper.findAll();
    }

    public List<Appointment> getAppointmentsByFilters(Long userId, Long doctorId, Long departmentId,
                                                       String status, LocalDate startDate, LocalDate endDate) {
        return appointmentMapper.findByFilters(userId, doctorId, departmentId, status, startDate, endDate);
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentMapper.findById(id);
    }

    @Transactional
    public Appointment createAppointment(Appointment appointment) {
        DoctorSchedule schedule = doctorScheduleMapper.findById(appointment.getScheduleId());
        if (schedule == null) {
            throw new RuntimeException("排班不存在");
        }
        if (schedule.getBookedCount() >= schedule.getMaxPatients()) {
            throw new RuntimeException("该时段已约满");
        }

        appointment.setStatus("PENDING");
        appointmentMapper.insert(appointment);
        doctorScheduleMapper.incrementBookedCount(appointment.getScheduleId());

        return appointmentMapper.findById(appointment.getId());
    }

    @Transactional
    public Appointment cancelAppointment(Long id) {
        Appointment appointment = appointmentMapper.findById(id);
        if (appointment == null) {
            throw new RuntimeException("预约不存在");
        }
        if ("CANCELLED".equals(appointment.getStatus())) {
            throw new RuntimeException("预约已取消");
        }
        if ("COMPLETED".equals(appointment.getStatus())) {
            throw new RuntimeException("预约已完成，无法取消");
        }

        appointmentMapper.updateStatus(id, "CANCELLED");
        doctorScheduleMapper.decrementBookedCount(appointment.getScheduleId());

        return appointmentMapper.findById(id);
    }

    public Appointment updateAppointmentStatus(Long id, String status) {
        appointmentMapper.updateStatus(id, status);
        return appointmentMapper.findById(id);
    }

    public Appointment updateAppointmentRemark(Long id, String remark) {
        appointmentMapper.updateRemark(id, remark);
        return appointmentMapper.findById(id);
    }

    public void deleteAppointment(Long id) {
        Appointment appointment = appointmentMapper.findById(id);
        if (appointment != null && !"CANCELLED".equals(appointment.getStatus()) && !"COMPLETED".equals(appointment.getStatus())) {
            doctorScheduleMapper.decrementBookedCount(appointment.getScheduleId());
        }
        appointmentMapper.delete(id);
    }
}
