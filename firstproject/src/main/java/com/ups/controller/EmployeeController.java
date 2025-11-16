package com.ups.controller;

import com.ups.DTO.EmployeeDTO;
import com.ups.Services.EmployeeServices;
import com.ups.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeServices employeeService;


    @PostMapping("/create")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }


    @GetMapping("/getall")
    public List<EmployeeDTO> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/getbyName/{name}")
    public Employee getByName(@PathVariable String name)
    {
        return employeeService.getByName(name);
    }

    @GetMapping("/getbyId/{id}")
    public EmployeeDTO getById(@PathVariable int id) {
        return employeeService.getById(id);
    }


    @PutMapping("/update/{id}")
    public Employee updateEmployee(@PathVariable int id, @RequestBody Employee employee) {
        return employeeService.updateEmployee(id, employee);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable int id) {
        return employeeService.deleteById(id);
    }

    @PostMapping("/moreuser")
    public void createUsers(@RequestBody List<Employee> employees)
    {

        employeeService.createAllEmployees(employees);
        return;
    }
}
