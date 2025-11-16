package com.ups.controller;

import com.ups.DTO.StudentDTO;
import com.ups.Services.StudentServices;
import com.ups.entity.Branch;
import com.ups.entity.Student;
import com.ups.exceptions.ResourceNotFoundException;
import com.ups.repository.BranchRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class UpsController {
    @Autowired
    StudentServices studentService;
    @Autowired
    BranchRepo branchRepo;
    @GetMapping(value = "/sayHello")
    String welcome()
    {
        return "Welcome to Our Application";
    }

    @GetMapping("/upshome")
    String greeting()
    {
        return "This is Our Home Page";
    }

    @GetMapping("/getall")
    public List<StudentDTO> getAllStudents() {
        return studentService.getAllStudents();
    }
    @ PostMapping("/create")
    public Student createStudent(@Valid @RequestBody Student student) {
        return studentService.createStudent(student);
    }

//    @PostMapping("/createstudent/{branchID}")
//    public Student createStudent(@RequestBody Student student,@PathVariable int branchID)
//    {
//        Optional<Branch> branch =branchRepo.findById(branchID);
//        if(!Optional.empty().isEmpty())
//        {
//
//        }
//    }
//
    @GetMapping("/getbyId/{id}")
    public StudentDTO getbyId(@PathVariable int id) throws ResourceNotFoundException {
        return studentService.getbyId(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deletebyid(@PathVariable int id)
    {
        return studentService.deletebyId(id);
    }
//
    @PutMapping("/update/{id}")
    public StudentDTO updateStudent(@PathVariable int id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }


}
