package com.itk.EmployeeManagement.service;

import com.itk.EmployeeManagement.dto.DepartmentRequest;
import com.itk.EmployeeManagement.dto.DepartmentResponse;
import com.itk.EmployeeManagement.exception.ResourceAlreadyExistsException;
import com.itk.EmployeeManagement.exception.ResourceCouldNotBeDeletedException;
import com.itk.EmployeeManagement.exception.ResourceNotFoundException;
import com.itk.EmployeeManagement.model.Department;
import com.itk.EmployeeManagement.repository.DepartmentRepository;
import com.itk.EmployeeManagement.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DepartmentService(DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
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
            throw new ResourceAlreadyExistsException(String.format("Отдел с названием %s уже существует", request.getName()));
        }
        Department department = new Department();
        department.setName(request.getName());
        Department savedDepartment = departmentRepository.save(department);
        return mapToResponse(savedDepartment);
    }

    @Transactional
    public DepartmentResponse updateDepartment(Long id, DepartmentRequest request) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(String.format("Отдел с ID %d не найден", id)));
        departmentRepository.findByName(request.getName()).ifPresent(existing -> {
                    if (!existing.getId().equals(id)) {
                        throw new ResourceAlreadyExistsException(String
                                .format("Отдел с таким названием %s уже существует", request.getName()));
                    }
                });
        department.setName(request.getName());
        Department updatedDepartment = departmentRepository.save(department);
        return mapToResponse(updatedDepartment);
    }

    @Transactional
    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(String.format("Отдел с ID %d не найден", id)));
        long employeeCount = employeeRepository.countByDepartmentId(id);
        if (employeeCount > 0) {
            throw new ResourceCouldNotBeDeletedException("Невозможно удалить отдел, так как в нем есть сотрудники");
        }
        departmentRepository.delete(department);
    }

    private DepartmentResponse mapToResponse(Department department) {
        DepartmentResponse response = new DepartmentResponse();
        response.setId(department.getId());
        response.setName(department.getName());
        return response;
    }
}
