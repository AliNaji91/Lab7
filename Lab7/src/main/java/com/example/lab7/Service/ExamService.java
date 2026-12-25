package com.example.lab7.Service;

import com.example.lab7.Model.Exam;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ExamService {

    ArrayList<Exam> exams = new ArrayList<>();

    public ArrayList<Exam> getAllExam() {
        return exams;
    }

    public boolean addExam(Exam exam) {
        for (Exam e : exams) {
            if (e.getId().equals(exam.getId())) {
                return false;
            }
        }
        exams.add(exam);
        return true;
    }



    public boolean updateExam(String id, Exam exam) {
        for (int i = 0; i < exams.size(); i++) {
            if (exams.get(i).getId().equals(id)) {
                exams.set(i, exam);
                return true;
            }
        }
        return false;
    }

    public boolean deleteExam(String id) {
        for (int i = 0; i < exams.size(); i++) {
            if (exams.get(i).getId().equals(id)) {
                exams.remove(i);
                return true;
            }
        }
        return false;
    }





    public Exam searchById(String id) {
        for (Exam e : exams) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }


    public ArrayList<Exam> getExamByTeacher(String nameTeacher) {
        ArrayList<Exam> result = new ArrayList<>();
        for (Exam e : exams) {
            if (e.getNameTeacher().equalsIgnoreCase(nameTeacher)) {
                result.add(e);
            }
        }
        return result;
    }



    public ArrayList<Exam> getLongExams() {
        ArrayList<Exam> result = new ArrayList<>();
        for (Exam e : exams) {
            if (e.getExamDuration() >= 60) {
                result.add(e);
            }
        }
        return result;
    }

    public ArrayList<Exam> getHighMarks() {
        ArrayList<Exam> result = new ArrayList<>();

        for (Exam e : exams) {
            if (e.getExamMark() >= 40) {
                result.add(e);
            }
        }
        return result;
    }



    public ArrayList<Exam> getShortExams() {
        ArrayList<Exam> result = new ArrayList<>();
        for (Exam e : exams) {
            if (e.getExamDuration() < 60) {
                result.add(e);
            }
        }
        return result;
    }
}