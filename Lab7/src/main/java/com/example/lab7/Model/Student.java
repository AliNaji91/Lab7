package com.example.lab7.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

    @NotEmpty(message = "idNumber: cannot be empty")
    @Size(min = 5, max = 5, message = "idNumber: should be 5 digits")
    @Pattern(regexp = "^44[0-9]+$", message = "idNumber: should start with 44")
    private String idNumber;

    @NotEmpty(message = "name: cannot be empty")
    @Size(min = 3, message = "name: should be more than 2 letters")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "name: should contain letters only")
    private String name;

    @NotEmpty(message = "major: cannot be empty")
    @Pattern(regexp = "^(Engineering|Computer|Medicine)$", message = "major: should be Engineering, Computer or Medicine")
    private String major;

    @AssertFalse(message = "studentTested: should be false")
    private boolean studentTested;
}