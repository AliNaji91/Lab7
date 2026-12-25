package com.example.lab7.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Assignment {

    @NotEmpty(message = "id: cannot be empty")
    private String id;

    @NotEmpty(message = "title: cannot be empty")
    @Size(min = 3, message = "title: should be more than 2 characters")
    private String title;

    @NotEmpty(message = "subject: cannot be empty")
    @Pattern(regexp = "^(Calculus|Java1|OOP1)$", message = "subject: should be Calculus, Java1 or OOP1")
    private String subject;

    @NotNull(message = "dueDate: cannot be null")
    @Future(message = "dueDate: should be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    @Min(value = 1, message = "totalMark: should be more than 0")
    @Max(value = 100, message = "totalMark: should be less than or equal 100")
    private int totalMark;
}