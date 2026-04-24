package com.example.demo.service;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository empRepo;

    @Autowired
    private ModelMapper modelMapper;

    public EmployeeDTO saveEmployee(EmployeeDTO employeeDto){
        Employee employee = modelMapper.map(employeeDto, Employee.class);
        employee = empRepo.save(employee);
        employeeDto = modelMapper.map(employee, EmployeeDTO.class);
        return employeeDto;
    }

    public Employee getEmployee(Long id){
        return empRepo.findById(id).get();
    }
}
