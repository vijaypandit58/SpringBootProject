package com.example.demo.controller;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeConroller {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("employee/{id}")
    private ResponseEntity<Employee>  getEmployeeDetails(@PathVariable Long id) {
        Employee emp = employeeService.getEmployee(id);
        return new ResponseEntity<>(emp, HttpStatus.OK);
    }

    @PostMapping("employee")
    private ResponseEntity<EmployeeDTO>  saveEmployeeDetails(@RequestBody EmployeeDTO employee) {
        employee = employeeService.saveEmployee(employee);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

}
