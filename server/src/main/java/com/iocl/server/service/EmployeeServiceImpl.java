package com.iocl.server.service;


import com.iocl.server.entiti.Employee;
import com.iocl.server.exception.EmployeeNotFoundException;
import com.iocl.server.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepo employeeRepo;
    @Override
    public Employee create(Employee emp) {
        Employee employee = new Employee();
        employee.setFirstName(emp.getFirstName());
        employee.setLastName(emp.getLastName());
        employee.setEmail(emp.getEmail());
        employee.setSalary(emp.getSalary());
        return employeeRepo.save(employee);
//        return null;
    }

    @Override
    public List<Employee> getAllEmployee() {

        return employeeRepo.findAll();
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee employee1 = employeeRepo.findById(id).orElseThrow(()->new EmployeeNotFoundException("Invalid Employee"));
        employee1.setFirstName(employee.getFirstName());
        employee1.setLastName(employee.getLastName());
        employee1.setSalary(employee.getSalary());
        employee1.setEmail(employee.getEmail());
        System.out.println(employee1.getSalary()+"  -------------------------------------- ");
        employeeRepo.save(employee1);
        return employee1;
    }

    @Override
    public Employee deleteEmployee(Long id) {
        Employee employee = employeeRepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Invalid Customer"));
         employeeRepo.deleteById(id);
         return  employee;
    }

    @Override
    public Employee getById(Long id) {
        Employee employee = employeeRepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Invalid Employee"));
        System.out.println("Employee in emp serviceImp---- "+ employee);
        return employee;

    }
}
