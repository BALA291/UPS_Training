package com.ups.Services;

import com.ups.DTO.EmployeeDTO;
import com.ups.entity.Employee;
import com.ups.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServices {

    @Autowired
    private EmployeeRepo employeeRepo;


    public Employee createEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }


    public List<EmployeeDTO> getAllEmployees() {
        List<Employee> employeeList=employeeRepo.findAll();
        List<EmployeeDTO> employeeDTOList=  employeeList.stream()
                .map(employee -> new EmployeeDTO(employee.getName(),employee.getRole(),employee.getSalary(),employee.getDepartment())).toList();
        return  employeeDTOList;
    }


    public EmployeeDTO getById(int id) {
        Employee exist= employeeRepo.findById(id).orElse(null);
        EmployeeDTO employeeDTO=new EmployeeDTO(exist.getName(),exist.getRole(),exist.getSalary(),exist.getDepartment());
        return employeeDTO;
    }


    public Employee updateEmployee(int id, Employee updatedEmployee) {
        Employee existing = employeeRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(updatedEmployee.getName());
            existing.setRole(updatedEmployee.getRole());
            existing.setSalary(updatedEmployee.getSalary());
            existing.setDepartment(updatedEmployee.getDepartment());
            return employeeRepo.save(existing);
        }
        return null;
    }


    public String deleteById(int id) {
        if (employeeRepo.existsById(id)) {
            employeeRepo.deleteById(id);
            return "Employee deleted successfully with ID: " + id;
        }
        return "Employee not found with ID: " + id;
    }

    public Employee getByName(String name) {
        return employeeRepo.findByName(name);
    }

    public List<Employee> createAllEmployees(List<Employee> employees) {
        return employeeRepo.saveAll(employees);
    }
}
