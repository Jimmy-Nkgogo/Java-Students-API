package com.example.students.model;

public class StudentModel {
    private int id;
    private String firstName;
    private String lastName;
    private double gpa;

    public StudentModel(int id, String firstName, String lastName, double gpa) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gpa = gpa;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGPA(double gpa) {
        this.gpa = gpa;
    }

    public int getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return this.firstName.toLowerCase() + this.lastName.toLowerCase() + "@varsity.com";
    }

    public double getGPA() {
        return this.gpa;
    }

}