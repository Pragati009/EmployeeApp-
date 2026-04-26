package com.example.employeeapp.repository;

import com.example.employeeapp.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {
    // Custom query method to find employees by department
    List<Employee> findByDepartment(String department);
    Page<Employee> findByDepartment(String department, Pageable pageable);

}
