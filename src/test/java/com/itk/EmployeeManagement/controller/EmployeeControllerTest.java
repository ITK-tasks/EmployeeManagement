package com.itk.EmployeeManagement.controller;

import com.itk.EmployeeManagement.dto.EmployeeRequest;
import com.itk.EmployeeManagement.dto.EmployeeResponse;
import com.itk.EmployeeManagement.projection.EmployeeProjection;
import com.itk.EmployeeManagement.service.EmployeeService;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private EmployeeService employeeService;

    @Test
    void testGetAllEmployees() throws Exception {
        PageRequest pageable = PageRequest.of(0, 10);
        Page<EmployeeProjection> page = new PageImpl<>(List.of(), pageable, 0);
        when(employeeService.getAllSlim(any())).thenReturn(page);
        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetEmployeeById() throws Exception {
        EmployeeResponse response = new EmployeeResponse();
        response.setId(1L);
        response.setFirstName("Иван");
        when(employeeService.getEmployeeById(1L)).thenReturn(response);
        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testCreateEmployee() throws Exception {
        EmployeeRequest request = new EmployeeRequest();
        request.setFirstName("Иван");
        request.setLastName("Петров");
        request.setPosition("Developer");
        request.setSalary(BigDecimal.valueOf(150000));
        request.setDepartmentId(1L);
        EmployeeResponse response = new EmployeeResponse();
        response.setId(1L);
        response.setFirstName("Иван");
        when(employeeService.createEmployee(any())).thenReturn(response);
        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testUpdateEmployee() throws Exception {
        EmployeeRequest request = new EmployeeRequest();
        request.setFirstName("Петр");
        request.setLastName("Иванов");
        request.setPosition("Senior Developer");
        request.setSalary(BigDecimal.valueOf(200000));
        request.setDepartmentId(1L);
        EmployeeResponse response = new EmployeeResponse();
        response.setId(1L);
        response.setFirstName("Петр");
        when(employeeService.updateEmployee(any(), any())).thenReturn(response);
        mockMvc.perform(put("/api/employees/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testDeleteEmployee() throws Exception {
        mockMvc.perform(delete("/api/employees/1"))
                .andExpect(status().isNoContent());
    }

}