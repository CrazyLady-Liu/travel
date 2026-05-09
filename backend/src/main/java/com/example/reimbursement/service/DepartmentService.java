package com.example.reimbursement.service;

import com.example.reimbursement.entity.Department;
import com.example.reimbursement.mapper.DepartmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentMapper departmentMapper;

    public List<Department> getAllDepartments() {
        return departmentMapper.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentMapper.findById(id);
    }

    public Department createDepartment(Department department) {
        departmentMapper.insert(department);
        return department;
    }

    public Department updateDepartment(Department department) {
        departmentMapper.update(department);
        return department;
    }

    public void deleteDepartment(Long id) {
        departmentMapper.delete(id);
    }
}
