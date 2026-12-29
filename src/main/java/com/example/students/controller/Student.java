package com.example.students.controller;


import com.example.students.data.UniversityData;
import com.example.students.model.StudentModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class Student {

    private final List<StudentModel> students = UniversityData.students;
    private final String API_URL = "/students";

    public Student() {
        students.add(new StudentModel(111, "Jimmy","Nkgogo",72.35));
        students.add(new StudentModel(222, "Delon","King",85.55));
    }

    @GetMapping(API_URL)
    public ResponseEntity<List<StudentModel>> getAllStudents() {
        return ResponseEntity.ok(students);
    }

    @GetMapping(API_URL + "/{id}")
    public ResponseEntity<StudentModel> getStudent(@PathVariable int id) {

        for (StudentModel student: students) {
            if (student.getId() == id) {
                return ResponseEntity.ok(student);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping(API_URL)
    public ResponseEntity<?> createStudent(@RequestBody StudentModel newStudent) {

        boolean exists = false;

        for (StudentModel student: students) {
            if (student.getId() == newStudent.getId()) {
                exists = true;
                break;
            }

        }
        if (!exists) {
            students.add(
                    new StudentModel(
                            newStudent.getId(), newStudent.getFirstName(),
                            newStudent.getLastName(),newStudent.getGPA()
                    ));
            return ResponseEntity.status(HttpStatus.CREATED).body(students);
        }
        return ResponseEntity.status(HttpStatus.CONFLICT).body("A student with that ID already exists");
    }

    @PutMapping(API_URL + "/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id, @RequestBody StudentModel updatedStudent) {

        for (StudentModel student: students) {
            if (student.getId() == id) {

                student.setFirstName(updatedStudent.getFirstName());
                student.setLastName(updatedStudent.getLastName());
                student.setGPA(updatedStudent.getGPA());
                return ResponseEntity.ok(student);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping(API_URL + "/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id) {

        boolean removed = students.removeIf(student -> student.getId() == id);
        if (removed) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}