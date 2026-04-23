package com.itk.EmployeeManagement.service;

import com.itk.EmployeeManagement.dto.DepartmentRequest;
import com.itk.EmployeeManagement.dto.DepartmentResponse;
import com.itk.EmployeeManagement.exception.ResourceAlreadyExists;
import com.itk.EmployeeManagement.exception.ResourceNotFoundException;
import com.itk.EmployeeManagement.model.Department;
import com.itk.EmployeeManagement.repository.DepartmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Transactional(readOnly = true)
    public Page<DepartmentResponse> getAllDepartments(Pageable pageable) {
        Page<Department> departments = departmentRepository.findAll(pageable);
        return departments.map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public DepartmentResponse getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(String.format("Отдел с ID %d не найден", id)));
        return mapToResponse(department);
    }

    @Transactional
    public DepartmentResponse createDepartment(DepartmentRequest request) {
        if (departmentRepository.findByName(request.getName()).isPresent()) {
            throw new ResourceAlreadyExists(String.format("Отдел с названием %s уже существует", request.getName()));
        }
        Department department = new Department();
        department.setName(request.getName());
        Department savedDepartment = departmentRepository.save(department);
        return mapToResponse(savedDepartment);
    }

    private DepartmentResponse mapToResponse(Department department) {
        DepartmentResponse response = new DepartmentResponse();
        response.setId(department.getId());
        response.setName(department.getName());
        return response;
    }
}
