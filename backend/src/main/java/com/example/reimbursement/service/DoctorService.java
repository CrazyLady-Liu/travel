package com.example.reimbursement.service;

import com.example.reimbursement.entity.Doctor;
import com.example.reimbursement.mapper.DoctorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    @Autowired
    private DoctorMapper doctorMapper;

    public List<Doctor> getAllDoctors() {
        return doctorMapper.findAll();
    }

    public List<Doctor> getDoctorsByDepartmentId(Long departmentId) {
        return doctorMapper.findByDepartmentId(departmentId);
    }

    public Doctor getDoctorById(Long id) {
        return doctorMapper.findById(id);
    }

    public Doctor createDoctor(Doctor doctor) {
        doctorMapper.insert(doctor);
        return doctor;
    }

    public Doctor updateDoctor(Doctor doctor) {
        doctorMapper.update(doctor);
        return doctor;
    }

    public void deleteDoctor(Long id) {
        doctorMapper.delete(id);
    }
}
