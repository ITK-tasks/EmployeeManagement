package com.itk.EmployeeManagement.controller;

import com.itk.EmployeeManagement.dto.DepartmentRequest;
import com.itk.EmployeeManagement.dto.DepartmentResponse;
import com.itk.EmployeeManagement.service.DepartmentService;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import tools.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import java.util.Collections;

@WebMvcTest(DepartmentController.class)
class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DepartmentService departmentService;

    @Test
    void getAllDepartments_ShouldReturnPageOfDepartments() throws Exception {
        PageRequest pageable = PageRequest.of(0, 10);
        DepartmentResponse response = new DepartmentResponse();
        response.setId(1L);
        response.setName("IT Department");
        Page<DepartmentResponse> page = new PageImpl<>(Collections.singletonList(response), pageable, 1);
        when(departmentService.getAllDepartments(
                any(PageRequest.class))).thenReturn(page);
        mockMvc.perform(get("/api/departments")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].name").value("IT Department"));
    }

    @Test
    void getDepartmentById_ShouldReturnDepartment() throws Exception {
        DepartmentResponse response = new DepartmentResponse();
        response.setId(1L);
        response.setName("IT Department");
        when(departmentService.getDepartmentById(1L)).thenReturn(response);
        mockMvc.perform(get("/api/departments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("IT Department"));
    }

    @Test
    void createDepartment_ShouldReturnCreatedDepartment() throws Exception {
        DepartmentRequest request = new DepartmentRequest();
        request.setName("New Department");
        DepartmentResponse response = new DepartmentResponse();
        response.setId(1L);
        response.setName("New Department");
        when(departmentService.createDepartment(
                any(DepartmentRequest.class))).thenReturn(response);
        mockMvc.perform(post("/api/departments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("New Department"));
    }

    @Test
    void updateDepartment_ShouldReturnUpdatedDepartment() throws Exception {
        DepartmentRequest request = new DepartmentRequest();
        request.setName("Updated Department");
        DepartmentResponse response = new DepartmentResponse();
        response.setId(1L);
        response.setName("Updated Department");
        when(departmentService.updateDepartment(eq(1L),
                any(DepartmentRequest.class))).thenReturn(response);
        mockMvc.perform(put("/api/departments/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Department"));
    }

    @Test
    void deleteDepartment_ShouldReturnNoContent() throws Exception {
        doNothing().when(departmentService).deleteDepartment(1L);
        mockMvc.perform(delete("/api/departments/1"))
                .andExpect(status().isNoContent());
    }


}
