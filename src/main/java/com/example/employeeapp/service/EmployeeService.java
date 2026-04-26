package com.example.employeeapp.service;

import com.example.employeeapp.model.Employee;
import com.example.employeeapp.repository.EmployeeRepository;
import com.example.employeeapp.specification.EmployeeSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Save or update an employee
    public Employee saveEmployee(Employee employee) {

        return employeeRepository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get employee by ID
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }
    // Delete employee by ID
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
    public List<Employee> findByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }
    public Page<Employee> getEmployeesByDepartmentPaged(String department, Pageable pageable) {
        return employeeRepository.findByDepartment(department, pageable);
    }

    public Page<Employee> searchEmployees(String search, String department, Boolean active, Pageable pageable) {
        Specification<Employee> spec = Specification
                .where(EmployeeSpecification.nameContains(search))
                .and(EmployeeSpecification.byDepartment(department))
                .and(EmployeeSpecification.isActive(active));
        return employeeRepository.findAll(spec, pageable);
    }





}
