package com.iocl.server.service;

import com.iocl.server.entiti.Employee;

import java.util.List;

public interface EmployeeService {
    Employee create(Employee emp);

    List<Employee> getAllEmployee();

    Employee updateEmployee(Long id, Employee employee);

    Employee deleteEmployee(Long id);

    Employee getById(Long id);
}
