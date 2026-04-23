package com.itk.EmployeeManagement.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class EmployeeRequest {

    @NotBlank(message = "Имя не может быть пустым")
    @Size(min = 2, max = 50, message = "Имя должно быть от 2 до 50 символов")
    private String firstName;

    @NotBlank(message = "Фамилия не может быть пустой")
    @Size(min = 2, max = 50, message = "Фамилия должна быть от 2 до 50 символов")
    private String lastName;

    @NotBlank(message = "Должность не может быть пустой")
    @Size(min = 2, max = 100, message = "Должность должна быть от 2 до 100 символов")
    private String position;

    @NotNull(message = "Зарплата не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Зарплата должна быть больше 0")
    private BigDecimal salary;

    @NotNull(message = "ID отдела не может быть пустым")
    private Long departmentId;
}