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

    public int getId() {
        return this.id;
    }
    public String getCourseName() {
        return this.courseName;
    }
    public String getCourseCode() {
        return this.courseCode;
    }
    public int getCapacity() {
        return this.capacity;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
