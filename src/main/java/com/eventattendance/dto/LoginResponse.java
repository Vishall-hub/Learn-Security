package com.eventattendance.dto;

import com.eventattendance.entity.Faculty;
import com.eventattendance.entity.Student;

public class LoginResponse {

    private int userId;
    private String username;
    private String role;

    private Faculty faculty;
    private Student student;

    public LoginResponse() {}

    public LoginResponse(int userId, String username, String role, Faculty faculty, Student student) {
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.faculty = faculty;
        this.student = student;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
