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

    public int getId() {
        return this.id;
    }
    public int getStudentId() {
        return this.studentId;
    }
    public int getCourseId() {
        return this.courseId;
    }
    public String getRegistrationDate() {
        return this.registrationDate;
    }
    public String getStatus() {
        return this.status;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
