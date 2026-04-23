package com.itk.EmployeeManagement.service;

import com.itk.EmployeeManagement.projection.EmployeeProjection;
import com.itk.EmployeeManagement.repository.DepartmentRepository;
import com.itk.EmployeeManagement.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public Page<EmployeeProjection> getAllSlim(Pageable pageable) {
        return employeeRepository.findAllProjected(pageable);
    }
}
