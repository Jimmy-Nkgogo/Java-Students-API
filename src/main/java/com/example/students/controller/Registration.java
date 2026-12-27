package com.example.students.controller;

import com.example.students.data.UniversityData;
import com.example.students.model.RegistrationModel;
import com.example.students.model.StudentModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class Registration {
    private List<RegistrationModel> registrations = UniversityData.registrations;

    public Registration() {

    }

//    @PostMapping("registrations/{id}")
//    public ResponseEntity<?> createRegistration(@PathVariable int id, @RequestBody RegistrationModel newRegistration) {
//
//        for (RegistrationModel registration: registrations) {
//
//        }
//    }
}
