package com.itk.EmployeeManagement.dto;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class EmployeeResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String position;
    private BigDecimal salary;
    private DepartmentInfo department;

    @Data
    public static class DepartmentInfo {
        private Long id;
        private String name;
    }
}