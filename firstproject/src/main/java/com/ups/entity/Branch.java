package com.ups.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ups.DTO.StudentDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "Branches")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Branch can't be Blank")
    @Size(min = 2,max=20)
    private String branchName;
    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL)
   @JsonIgnore
    private List<Student> student;
}
