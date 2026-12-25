package com.example.lab7.Controller;

import com.example.lab7.API.ApiResponse;
import com.example.lab7.Model.Student;
import com.example.lab7.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllStudent() {
        ArrayList<Student> students = studentService.getAllStudent();
        return ResponseEntity.status(200).body(students);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isAdded = studentService.addStudent(student);

        if (isAdded) {
            return ResponseEntity.status(200).body(new ApiResponse("Student added."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID already exists."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = studentService.updateStudent(id, student);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Student updated."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id) {
        boolean isDeleted = studentService.deleteStudent(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Student deleted."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found."));
    }

    @GetMapping("/get/id/{id}")
    public ResponseEntity<?> searchById(@PathVariable String id) {
        Student student = studentService.searchByIdNumber(id);

        if (student == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Student not found."));
        }
        return ResponseEntity.status(200).body(student);
    }

    @GetMapping("/get/major/{major}")
    public ResponseEntity<?> byMajor(@PathVariable String major) {
        ArrayList<Student> students = studentService.byMajor(major);
        return ResponseEntity.status(200).body(students);
    }

    @GetMapping("/get/tested")
    public ResponseEntity<?> getTestedStudents() {
        return ResponseEntity.status(200).body(studentService.getTestedStudents());
    }

    @GetMapping("/get/not-tested")
    public ResponseEntity<?> getNotTestedStudents() {
        return ResponseEntity.status(200).body(studentService.getNotTestedStudents());
    }

    @PutMapping("/update/exam-status/{id}")
    public ResponseEntity<?> updateExamStatus(@PathVariable String id) {
        boolean isUpdated = studentService.updateExamStatus(id);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Student exam status updated."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found or already tested."));
    }
}