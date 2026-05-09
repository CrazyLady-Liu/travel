package com.example.reimbursement.service;

import com.example.reimbursement.entity.DoctorSchedule;
import com.example.reimbursement.mapper.DoctorScheduleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DoctorScheduleService {
    @Autowired
    private DoctorScheduleMapper doctorScheduleMapper;

    public List<DoctorSchedule> getSchedulesByDoctorId(Long doctorId) {
        return doctorScheduleMapper.findByDoctorId(doctorId);
    }

    public List<DoctorSchedule> getSchedulesByDateRange(LocalDate startDate, LocalDate endDate) {
        return doctorScheduleMapper.findByDateRange(startDate, endDate);
    }

    public DoctorSchedule getScheduleById(Long id) {
        return doctorScheduleMapper.findById(id);
    }

    public DoctorSchedule createSchedule(DoctorSchedule schedule) {
        doctorScheduleMapper.insert(schedule);
        return schedule;
    }

    public DoctorSchedule updateSchedule(DoctorSchedule schedule) {
        doctorScheduleMapper.update(schedule);
        return schedule;
    }

    public void deleteSchedule(Long id) {
        doctorScheduleMapper.delete(id);
    }
}
