package com.ups.Services;

import com.ups.entity.Branch;
import com.ups.entity.Student;
import com.ups.repository.StudentRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class StudentServicesTest {

    @Mock
    StudentRepo studentRepo;

    @InjectMocks
    StudentServices studentServices;
    @Test
    void createStudent() {
        Student std=new Student();
        std.setId(110);
        std.setName("name");
        std.setDedpartment("aids");
        std.setPassword("Bala");
        std.setBranch(new Branch());
        Mockito.when(studentRepo.save(std)).thenReturn(std);
        Student savedStudent=studentServices.createStudent(std);
        Assertions.assertEquals("name",savedStudent.getName());

    }

    @Test
    void getAllStudents() {
    }
}