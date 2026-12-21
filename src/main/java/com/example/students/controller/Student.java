package com.example.students.controller;


import com.example.students.model.StudentModel;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Student {

    private final List<StudentModel> students = new ArrayList();

    public Student() {
        students.add(new StudentModel(111, "Jimmy","Nkgogo",72.35));
        students.add(new StudentModel(222, "Delon","King",85.55));
    }

    @GetMapping
    public String helloWorld() {
        return "Hello World!";
    }
    @GetMapping("/students")
    public List<StudentModel> getAllStudents() {
        return students;
    }
}
