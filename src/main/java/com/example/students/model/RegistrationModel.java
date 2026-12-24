package com.example.students.model;

public class RegistrationModel {
    private int id;
    private int studentId;
    private int courseId;
    private String registrationDate;
    private String status;

    public RegistrationModel() {}
    public RegistrationModel(int id, int studentId, int courseId, String registrationDate, String status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    int getId() {
        return this.id;
    }
    int getStudentId() {
        return this.studentId;
    }
    int getCourseId() {
        return this.courseId;
    }
    String getRegistrationDate() {
        return this.registrationDate;
    }
    String getStatus() {
        return this.status;
    }

    void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }
    void setStatus(String status) {
        this.status = status;
    }
}
