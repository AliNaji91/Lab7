package com.example.lab7.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Exam {

    @NotEmpty(message = "id: cannot be empty")
    private String id;

    @NotEmpty(message = "title: cannot be empty")
    @Pattern(regexp = "^(Calculus|Java1|OOP1)$", message = "title: should be Calculus, Java1 or OOP1")
    private String title;

    @NotEmpty(message = "nameTeacher: cannot be empty")
    @Size(min = 3, message = "nameTeacher: should be more than 2 letters")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "nameTeacher: should contain letters only")
    private String nameTeacher;

    @Min(value = 20, message = "examDuration: should be more than 20")
    @Max(value = 120, message = "examDuration: should be less than 120")
    private int examDuration;

    @Min(value = 10, message = "examMark: should be more than 10")
    @Max(value = 60, message = "examMark: should be less than 60")
    private int examMark;
}