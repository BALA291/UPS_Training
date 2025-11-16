package com.ups.Services;

import com.ups.DTO.StudentDTO;
import com.ups.entity.Student;
import com.ups.exceptions.ResourceNotFoundException;
import com.ups.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServices {

    @Autowired
    StudentRepo studentRepo;

    public List<StudentDTO> getAllStudents() {

        List<Student> listOfStudent= studentRepo.findAll();

        return listOfStudent.stream()
                .map(student -> new StudentDTO(student.getName(),student.getDedpartment(),student.getBranch().getBranchName())).toList();
    }

    public Student createStudent(Student student) {

        Student exist=studentRepo.save(student);
        StudentDTO studentDTO=new StudentDTO(exist.getName(), exist.getDedpartment(), exist.getBranch().getBranchName());
        return student;
    }

    public StudentDTO getbyId(int id) throws ResourceNotFoundException {

        Student exist = studentRepo.findById(id).get();
        StudentDTO student=new StudentDTO(exist.getName(), exist.getDedpartment(), exist.getBranch().getBranchName());
        return student;
                //.orElseThrow(()->new ResourceNotFoundException("Student not found"));
    }

    public String deletebyId(int id) {
        if(studentRepo.findById(id).isEmpty())
        {
            return "Student not found";
        }
        studentRepo.deleteById(id);
        return "Student got deleted";
    }

    public StudentDTO updateStudent(int id, Student student) {
        Student existing=studentRepo.findById(id).orElse(null);
        if(!existing.equals(null))
        {
            existing.setName(student.getName());
            existing.setDedpartment(student.getDedpartment());
            existing.setId(student.getId());
            Student newExisting= studentRepo.save(existing);
            return new StudentDTO(newExisting.getName(),newExisting.getDedpartment(),newExisting.getBranch().getBranchName());
        }
        return null;
    }
}
