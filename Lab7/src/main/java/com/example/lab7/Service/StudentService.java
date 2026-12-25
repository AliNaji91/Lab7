package com.example.lab7.Service;

import com.example.lab7.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getAllStudent() {
        return students;
    }



    public boolean addStudent(Student student) {
        for (Student s : students) {
            if (s.getIdNumber().equals(student.getIdNumber())) {
                return false;
            }
        }
        students.add(student);
        return true;
    }

    public boolean updateStudent(String idNumber, Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getIdNumber().equals(idNumber)) {
                students.set(i, student);
                return true;
            }
        }
        return false;
    }




    public boolean deleteStudent(String idNumber) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getIdNumber().equals(idNumber)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public Student searchByIdNumber(String idNumber) {
        for (Student s : students) {
            if (s.getIdNumber().equals(idNumber)) {
                return s;
            }
        }
        return null;
    }


    public ArrayList<Student> byMajor(String major) {
        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMajor().equalsIgnoreCase(major)) {
                result.add(s);
            }
        }
        return result;
    }

    public ArrayList<Student> getTestedStudents() {
        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.isStudentTested()) {
                result.add(s);
            }
        }
        return result;
    }




    public ArrayList<Student> getNotTestedStudents() {
        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (!s.isStudentTested()) {
                result.add(s);
            }
        }
        return result;
    }


    public boolean updateExamStatus(String idNumber) {
        for (Student s : students) {
            if (s.getIdNumber().equals(idNumber)) {
                if (s.isStudentTested()) {
                    return false;
                }
                s.setStudentTested(true);
                return true;
            }
        }
        return false;
    }
}