package com.example.lab7.Controller;

import com.example.lab7.API.ApiResponse;
import com.example.lab7.Model.Exam;
import com.example.lab7.Service.ExamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/exam")
public class ExamController {

    private final ExamService examService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllExam() {
        ArrayList<Exam> exams = examService.getAllExam();
        return ResponseEntity.status(200).body(exams);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addExam(@RequestBody @Valid Exam exam, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isAdded = examService.addExam(exam);

        if (isAdded) {
            return ResponseEntity.status(200).body(new ApiResponse("Exam added."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID already exists."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateExam(@PathVariable String id, @RequestBody @Valid Exam exam, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = examService.updateExam(id, exam);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Exam updated."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Exam not found."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteExam(@PathVariable String id) {
        boolean isDeleted = examService.deleteExam(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Exam deleted."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Exam not found."));
    }

    @GetMapping("/get/id/{id}")
    public ResponseEntity<?> searchById(@PathVariable String id) {
        Exam exam = examService.searchById(id);

        if (exam == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Exam not found."));
        }
        return ResponseEntity.status(200).body(exam);
    }

    @GetMapping("/get/teacher/{nameTeacher}")
    public ResponseEntity<?> getExamByTeacher(@PathVariable String nameTeacher) {
        ArrayList<Exam> exams = examService.getExamByTeacher(nameTeacher);
        return ResponseEntity.status(200).body(exams);
    }

    @GetMapping("/get/long-exams")
    public ResponseEntity<?> getLongExams() {
        return ResponseEntity.status(200).body(examService.getLongExams());
    }

    @GetMapping("/get/high-marks")
    public ResponseEntity<?> getHighMarks() {
        return ResponseEntity.status(200).body(examService.getHighMarks());
    }

    @GetMapping("/get/short-exams")
    public ResponseEntity<?> getShortExams() {
        return ResponseEntity.status(200).body(examService.getShortExams());
    }
}