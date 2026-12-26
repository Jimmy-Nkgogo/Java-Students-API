package com.example.students.controller;

import com.example.students.model.CourseModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class Course {
    private List<CourseModel> courses = new ArrayList<>();

    public Course() {
        courses.add(new CourseModel(101, "Advanced Programming", "ADP101", 30));
        courses.add(new CourseModel(102, "Advanced Databases", "ADB102", 25));
        courses.add(new CourseModel(103, "Business Analysis", "BA103", 40));
    }

    @GetMapping("/courses")
    public ResponseEntity<List<CourseModel>> getAllCourses() {
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<CourseModel> getCourse(@PathVariable int id) {

        for (CourseModel course: courses) {
            if (course.getId() == id) {
                return ResponseEntity.status(HttpStatus.FOUND).body(course);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
