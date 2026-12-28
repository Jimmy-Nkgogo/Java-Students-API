package com.example.students.controller;

import com.example.students.data.UniversityData;
import com.example.students.model.CourseModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class Course {
    private final List<CourseModel> courses = UniversityData.courses;
    private final String API_URL = "/courses";
    public Course() {
        courses.add(new CourseModel(101, "Advanced Programming", "ADP101", 30));
        courses.add(new CourseModel(102, "Advanced Databases", "ADB102", 25));
        courses.add(new CourseModel(103, "Business Analysis", "BA103", 40));
    }

    @GetMapping(API_URL)
    public ResponseEntity<List<CourseModel>> getAllCourses() {
        return ResponseEntity.ok(courses);
    }

    @GetMapping(API_URL + "/{id}")
    public ResponseEntity<CourseModel> getCourse(@PathVariable int id) {

        for (CourseModel course: courses) {
            if (course.getId() == id) {
                return ResponseEntity.status(HttpStatus.FOUND).body(course);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping(API_URL)
    public ResponseEntity<?> createCourse(@RequestBody CourseModel newCourse) {

        for (CourseModel course: courses) {
            if (course.getId() == newCourse.getId()) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
        }

        courses.add(new CourseModel( newCourse.getId(),newCourse.getCourseName(), newCourse.getCourseCode(), newCourse.getCapacity()));
        return ResponseEntity.status(HttpStatus.CREATED).body(newCourse);
    }

    @PatchMapping(API_URL + "/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id, @RequestBody CourseModel updatedCourse) {

        for (CourseModel course: courses) {
            if (course.getId() == id) {
                if (updatedCourse.getCourseName() != null  && !updatedCourse.getCourseName().isEmpty()) {
                    course.setCourseName(updatedCourse.getCourseName());
                }
                if (updatedCourse.getCourseCode() != null && !updatedCourse.getCourseCode().isEmpty()) {
                    course.setCourseCode(updatedCourse.getCourseCode());
                }
                if (updatedCourse.getCapacity() > 0) {
                    course.setCapacity(updatedCourse.getCapacity());
                }

                return ResponseEntity.status(HttpStatus.OK).body(updatedCourse);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping(API_URL + "/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable int id) {

        boolean removed = courses.removeIf(course -> course.getId() == id);

        if (!removed) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}