package com.example.employeeapp.controller;

import com.example.employeeapp.controller.EmployeeController;
import com.example.employeeapp.model.Employee;
import com.example.employeeapp.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class) // Load ONLY the EmployeeController and related MVC components (not full Spring app)
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc; // Used to simulate HTTP requests to controller (GET, POST, PUT, DELETE)

    private EmployeeService employeeService; // Mocked version of EmployeeService - lets you fake method behavior

    @Autowired
    private ObjectMapper objectMapper; // Used to convert Java objects to/from JSON

    private Employee makeEmployee(Long id, String name, String department) {
        Employee e = new Employee();
        e.setId(id);
        e.setName(name);
        e.setDepartment(department);
        return e;
    }

    @Test
    void testGetAllEmployees() throws Exception {
        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetEmployeeById() throws Exception {
        Employee employee = makeEmployee(1L, "Alice", "HR");
        Mockito.when(employeeService.getEmployeeById(1L)).thenReturn(Optional.of(employee));

        mockMvc.perform(get("/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Alice"));
    }

    @Test
    void testCreateEmployee() throws Exception {
        Employee employee = makeEmployee(null, "Charlie", "Finance");
        Employee savedEmployee = makeEmployee(3L, "Charlie", "Finance");

        Mockito.when(employeeService.saveEmployee(any(Employee.class))).thenReturn(savedEmployee);

        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(3));
    }

    @Test
    void testGetEmployeeById_NotFound() throws Exception {
        Mockito.when(employeeService.getEmployeeById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/employees/99"))
                .andExpect(status().isNotFound());
    }
}
