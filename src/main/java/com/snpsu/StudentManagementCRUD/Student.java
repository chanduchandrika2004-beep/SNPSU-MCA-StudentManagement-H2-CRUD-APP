package com.snpsu.StudentManagementCRUD;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity // Generating the student table
public class Student {
    @Id// Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto_Increment
    private Long id;
    private String name;
    private String course;
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
}
