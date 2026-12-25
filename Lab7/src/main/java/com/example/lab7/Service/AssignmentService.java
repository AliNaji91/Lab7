package com.example.lab7.Service;

import com.example.lab7.Model.Assignment;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class AssignmentService {

    ArrayList<Assignment> assignments = new ArrayList<>();

    public ArrayList<Assignment> getAllAssignment() {
        return assignments;
    }

    public boolean addAssignment(Assignment assignment) {
        for (Assignment a : assignments) {
            if (a.getId().equals(assignment.getId())) {
                return false;
            }
        }
        assignments.add(assignment);
        return true;
    }

    public boolean updateAssignment(String id, Assignment assignment) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                assignments.set(i, assignment);
                return true;
            }
        }
        return false;
    }

    public boolean deleteAssignment(String id) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                assignments.remove(i);
                return true;
            }
        }
        return false;
    }

    public Assignment searchById(String id) {
        for (Assignment a : assignments) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }

    public ArrayList<Assignment> getAssignmentBySubject(String subject) {
        ArrayList<Assignment> result = new ArrayList<>();

        for (Assignment a : assignments) {
            if (a.getSubject().equalsIgnoreCase(subject)) {
                result.add(a);
            }
        }
        return result;
    }

    public ArrayList<Assignment> getHighMarks() {
        ArrayList<Assignment> result = new ArrayList<>();

        for (Assignment a : assignments) {
            if (a.getTotalMark() >= 80) {
                result.add(a);
            }
        }
        return result;
    }

    public ArrayList<Assignment> getAssignmentsAfterDate(LocalDate date) {
        ArrayList<Assignment> result = new ArrayList<>();

        for (Assignment a : assignments) {
            if (a.getDueDate().isAfter(date)) {
                result.add(a);
            }
        }
        return result;
    }

    public ArrayList<Assignment> getAssignmentsBeforeDate(LocalDate date) {
        ArrayList<Assignment> result = new ArrayList<>();

        for (Assignment a : assignments) {
            if (a.getDueDate().isBefore(date)) {
                result.add(a);
            }
        }
        return result;
    }
}