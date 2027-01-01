package com.example.students.service;

import com.example.students.data.UniversityData;
import com.example.students.model.CourseModel;
import com.example.students.model.RegistrationModel;
import com.example.students.model.StudentModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {

    private final List<StudentModel> students = UniversityData.students;
    private final List<CourseModel> courses = UniversityData.courses;
    private final List<RegistrationModel> registrations = UniversityData.registrations;

    public ResponseEntity<?> createRegistration(RegistrationModel newRegistration) {

        boolean studentFound = false;
        boolean courseFound = false;

        for (StudentModel student: students) {
            if (student.getId() == newRegistration.getStudentId()) {
                studentFound = true;
                break;
            }
        }
        for (CourseModel course: courses) {
            if (course.getId() == newRegistration.getCourseId()) {
                courseFound = true;
                break;
            }
        }

        if (!studentFound || !courseFound) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student ID or Course ID does not exist.");
        }
        registrations.add(
                new RegistrationModel(
                        newRegistration.getId(),newRegistration.getStudentId(),
                        newRegistration.getCourseId(), newRegistration.getRegistrationDate(), newRegistration.getStatus()
                )
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(registrations);
    }
}
