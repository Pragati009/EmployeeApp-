package com.example.employeeapp.specification;

import com.example.employeeapp.model.Employee;
import org.springframework.data.jpa.domain.Specification;

public class EmployeeSpecification {

    public static Specification<Employee> nameContains(String search) {
        return (root, query, cb) ->
                search == null ? null : cb.like(cb.lower(root.get("name")), "%" + search.toLowerCase() + "%");
    }

    public static Specification<Employee> byDepartment(String department) {
        return (root, query, cb) ->
                department == null ? null : cb.equal(cb.lower(root.get("department")), department.toLowerCase());
    }

    public static Specification<Employee> isActive(Boolean active) {
        return (root, query, cb) ->
                active == null ? null : cb.equal(root.get("active"), active);
    }
}
