package com.itk.EmployeeManagement.repository;

import com.itk.EmployeeManagement.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}