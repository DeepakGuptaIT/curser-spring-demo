package com.example.demo.employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> listEmployees();

    Employee getEmployee(Long id);

    Employee createEmployee(Employee employee);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);
}

