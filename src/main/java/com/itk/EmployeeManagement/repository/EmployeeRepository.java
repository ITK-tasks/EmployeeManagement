package com.itk.EmployeeManagement.repository;

import com.itk.EmployeeManagement.model.Employee;
import com.itk.EmployeeManagement.projection.EmployeeProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query(value = """
            SELECT e.firstName AS firstName,
                   e.lastName AS lastName,
                   e.position AS position,
                   d.name AS departmentName
                   FROM Employee e JOIN e.department d""")
    Page<EmployeeProjection> findAllProjected(Pageable pageable);

    long countByDepartmentId(Long departmentId);
}
