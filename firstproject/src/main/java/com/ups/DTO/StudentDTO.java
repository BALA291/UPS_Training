package com.ups.DTO;

import com.ups.entity.Branch;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {

        @NotBlank(message = "Name should not be blank")
        private String name;
       private String dedpartment;
        private String branch;



}
