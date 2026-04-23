package com.itk.EmployeeManagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DepartmentRequest {

    @NotBlank(message = "Название отдела не может быть пустым")
    @Size(min = 2, max = 100, message = "Название отдела должно быть от 2 до 100 символов")
    private String name;
}
