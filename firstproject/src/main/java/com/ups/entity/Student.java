package com.ups.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Ups_students")
public class Student {
    @Id
    int id;

    @NotBlank(message = "Name should not be blank")
    String name;
    @Column(name = "department")
    String dedpartment;


    @ManyToOne
    Branch branch;

    String password;

}
