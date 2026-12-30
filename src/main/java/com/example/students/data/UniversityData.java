package com.example.students.data;

import com.example.students.model.CourseModel;
import com.example.students.model.RegistrationModel;
import com.example.students.model.StudentModel;

import java.util.ArrayList;
import java.util.List;

public class UniversityData {
    public static final List<StudentModel> students = new ArrayList<>();
    public static final List<CourseModel> courses = new ArrayList<>();
    public static final List<RegistrationModel> registrations = new ArrayList<>();

    static {
        students.add(new StudentModel(111, "Jimmy", "Nkgogo", 72.35));
        students.add(new StudentModel(222, "Delon", "King", 85.55));

        courses.add(new CourseModel(101, "Advanced Programming", "ADP101", 30));
        courses.add(new CourseModel(102, "Advanced Databases", "ADB102", 25));
        courses.add(new CourseModel(103, "Business Analysis", "BA103", 40));

        registrations.add(new RegistrationModel(5, 111, 101, "26-12-2026", "ACTIVE"));
    }
}
