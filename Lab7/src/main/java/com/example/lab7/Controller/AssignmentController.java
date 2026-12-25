package com.example.lab7.Controller;

import com.example.lab7.API.ApiResponse;
import com.example.lab7.Model.Assignment;
import com.example.lab7.Service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/assignment")
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllAssignment() {
        ArrayList<Assignment> assignments = assignmentService.getAllAssignment();
        return ResponseEntity.status(200).body(assignments);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAssignment(@RequestBody @Valid Assignment assignment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isAdded = assignmentService.addAssignment(assignment);

        if (isAdded) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment added."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID already exists."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable String id, @RequestBody @Valid Assignment assignment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = assignmentService.updateAssignment(id, assignment);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment updated."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Assignment not found."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssignment(@PathVariable String id) {
        boolean isDeleted = assignmentService.deleteAssignment(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment deleted."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Assignment not found."));
    }

    @GetMapping("/get/id/{id}")
    public ResponseEntity<?> searchById(@PathVariable String id) {
        Assignment assignment = assignmentService.searchById(id);

        if (assignment == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Assignment not found."));
        }
        return ResponseEntity.status(200).body(assignment);
    }

    @GetMapping("/get/subject/{subject}")
    public ResponseEntity<?> getAssignmentBySubject(@PathVariable String subject) {
        ArrayList<Assignment> assignments = assignmentService.getAssignmentBySubject(subject);
        return ResponseEntity.status(200).body(assignments);
    }

    @GetMapping("/get/high-marks")
    public ResponseEntity<?> getHighMarks() {
        return ResponseEntity.status(200).body(assignmentService.getHighMarks());
    }

    @GetMapping("/get/after-date/{date}")
    public ResponseEntity<?> getAssignmentsAfterDate(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        return ResponseEntity.status(200).body(assignmentService.getAssignmentsAfterDate(date));
    }

    @GetMapping("/get/before-date/{date}")
    public ResponseEntity<?> getAssignmentsBeforeDate(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        return ResponseEntity.status(200).body(assignmentService.getAssignmentsBeforeDate(date));
    }
}