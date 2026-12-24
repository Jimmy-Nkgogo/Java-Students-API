package com.example.students.model;

public class CourseModel {
    private int id;
    private String courseName;
    private String courseCode;
    private int capacity;

    public CourseModel() {

    }
    public CourseModel(int id, String courseName, String courseCode, int capacity) {
        this.id = id;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.capacity = capacity;
    }

    int getId() {
        return this.id;
    }
    String getCourseName() {
        return this.courseName;
    }
    String getCourseCode() {
        return this.courseCode;
    }
    int getCapacity() {
        return this.capacity;
    }

    void setId(int id) {
        this.id = id;
    }
    void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
