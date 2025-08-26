package com.iocl.server.controller;


import com.iocl.server.entiti.Employee;
import com.iocl.server.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @PostMapping("/add")
    public ResponseEntity create(@RequestBody Employee emp) {
        System.out.println("employeee -------------------------"+ emp);
        try {
            Employee res = employeeService.create(emp);
            return new ResponseEntity<>(res,HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/getAll")
    public ResponseEntity getAllEmployee(){
        try{
            List<Employee> res = employeeService.getAllEmployee();
            return new ResponseEntity<>(res, HttpStatus.ACCEPTED);
        }catch (Exception e){
            return  new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
        System.out.println(" updateEmployee in controller -------------------------------------- ");

        try{
            Employee emp = employeeService.updateEmployee(id, employee);
            return new ResponseEntity(emp, HttpStatus.ACCEPTED);
        }catch (Exception e){
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteEmployee(@PathVariable Long id){
        try {
            Employee emp = employeeService.deleteEmployee(id);
            return new ResponseEntity(emp,HttpStatus.ACCEPTED);
        }catch (Exception e){
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity getById(@PathVariable Long id){
        try{
            Employee emp = employeeService.getById(id);
            return new ResponseEntity(emp, HttpStatus.ACCEPTED);
        }catch (Exception e){
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

}
