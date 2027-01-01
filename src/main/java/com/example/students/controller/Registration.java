package com.example.students.controller;

import com.example.students.data.UniversityData;
import com.example.students.model.CourseModel;
import com.example.students.model.RegistrationModel;
import com.example.students.model.StudentModel;
import com.example.students.service.RegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.example.students.data.UniversityData.courses;
import static com.example.students.data.UniversityData.students;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class Registration {
    private final List<RegistrationModel> registrations = UniversityData.registrations;
    private final String API_URL = "/registrations";
    private final RegistrationService registrationService;

    public Registration(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping(API_URL)
    public ResponseEntity<List<RegistrationModel>> getAllRegistrations() {
        return ResponseEntity.status(HttpStatus.OK).body(registrations);
    }

    @GetMapping(API_URL + "/{id}")
    public ResponseEntity<RegistrationModel> getRegistration(@PathVariable int id) {
        for (RegistrationModel registration: registrations) {
            if (registration.getId() == id) {
                return ResponseEntity.status(HttpStatus.OK).body(registration);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping(API_URL)
    public ResponseEntity<?> createRegistration(@RequestBody RegistrationModel newRegistration) {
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

    @PatchMapping(API_URL + "/{id}")
    public ResponseEntity<?> updateRegistration(@PathVariable int id, @RequestBody RegistrationModel updatedRegistration) {
        boolean registrationExists = false;
        boolean studentExists = false;
        boolean courseExists = false;
        for (RegistrationModel registrationModel: registrations) {
            if (registrationModel.getId() == id) {
                registrationExists = true;
                break;
            }
        }

        for (StudentModel student: students) {
            if (student.getId() == updatedRegistration.getStudentId()) {
                studentExists = true;
                break;
            }
        }

        for (CourseModel course: courses) {
            if (course.getId() == updatedRegistration.getCourseId()) {
                courseExists = true;
                break;
            }
        }

        if (!registrationExists) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("A registration with that ID doesn't exist");
        }

        if (!studentExists) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("A student with that ID doesn't exist");
        }
        if (!courseExists) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("A course with that ID doesn't exist");
        }

        for (RegistrationModel registration: registrations) {
            if (registration.getId() == id) {
                registration.setStatus(updatedRegistration.getStatus());
                registration.setRegistrationDate(updatedRegistration.getRegistrationDate());
            }
        }

        return ResponseEntity.status(HttpStatus.OK).body(registrations);
    }

    @DeleteMapping(API_URL + "/{id}")
    public ResponseEntity<?> deleteRegistration(@PathVariable int id) {
        boolean removed = registrations.removeIf(registration -> registration.getId() == id);

        if (!removed) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Registration not found");
        }

        return ResponseEntity.status(HttpStatus.OK).body(registrations);
    }
}
