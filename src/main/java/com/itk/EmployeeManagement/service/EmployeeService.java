package com.itk.EmployeeManagement.service;

import com.itk.EmployeeManagement.dto.EmployeeResponse;
import com.itk.EmployeeManagement.exception.ResourceNotFoundException;
import com.itk.EmployeeManagement.model.Employee;
import com.itk.EmployeeManagement.projection.EmployeeProjection;
import com.itk.EmployeeManagement.repository.DepartmentRepository;
import com.itk.EmployeeManagement.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional(readOnly = true)
    public Page<EmployeeProjection> getAllSlim(Pageable pageable) {
        return employeeRepository.findAllProjected(pageable);
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(String.format("Сотрудник с ID %d не найден", id)));
        return mapToResponse(employee);
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        EmployeeResponse response = new EmployeeResponse();
        response.setId(employee.getId());
        response.setFirstName(employee.getFirstName());
        response.setLastName(employee.getLastName());
        response.setPosition(employee.getPosition());
        response.setSalary(employee.getSalary());
        EmployeeResponse.DepartmentInfo departmentInfo = new EmployeeResponse.DepartmentInfo();
        departmentInfo.setId(employee.getDepartment().getId());
        departmentInfo.setName(employee.getDepartment().getName());
        response.setDepartment(departmentInfo);
        return response;
    }
}
