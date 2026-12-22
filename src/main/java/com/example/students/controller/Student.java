package com.example.students.controller;


import com.example.students.model.StudentModel;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Student {

    private List<StudentModel> students = new ArrayList();

    public Student() {
        students.add(new StudentModel(111, "Jimmy","Nkgogo",72.35));
        students.add(new StudentModel(222, "Delon","King",85.55));
    }

    @GetMapping("/students")
    public List<StudentModel> getAllStudents() {
        return students;
    }

    @GetMapping("/students/{id}")
    public StudentModel getStudent(@PathVariable int id) {

        for (StudentModel student: students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    @PostMapping("/students")
    public List<StudentModel> createStudent(@RequestBody StudentModel newStudent) {

        boolean exists = false;

        for (StudentModel student: students) {
            if (student.getId() == newStudent.getId()) {
               exists = true;
            }

        }
        if (!exists) {
            students.add(
                    new StudentModel(
                            newStudent.getId(), newStudent.getFirstName(),
                            newStudent.getLastName(),newStudent.getGPA()
                    ));
            return students;
        }
        return students; // just return all the students if someone submits a student with a same id
    }

    @PutMapping("/students/{id}")
    public List<StudentModel> updateStudent(@PathVariable int id, @RequestBody StudentModel updatedStudent) {

        for (StudentModel student: students) {
            if (student.getId() == id) {
                student.setFirstName(updatedStudent.getFirstName());
                student.setLastName(updatedStudent.getLastName());
                student.setGPA(updatedStudent.getGPA());
            }
        }

        return students; // return all the students if nothing is updated
    }

    @DeleteMapping("/students/{id}")
    public List<StudentModel> deleteStudent(@PathVariable int id) {

        students.removeIf(student -> student.getId() == id);
        return students;
    }
}
