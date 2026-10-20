package com.crud.studentManagementSystem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student")
public class Student {
    @Id
    private int id;

    @Column(name = "first_name", length = 20)
    private String firstName;

    // Database ke exact column name "lastName" se match karne ke liye:
    @Column(name = "last_name", length = 20)
    private String lastName;

    // Database ke exact column name "class" se match karne ke liye:
    @Column(name = "class", length = 10)
    private String studentClass;

    //  below are Getters Setters and toString Method

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", className='" + studentClass + '\'' +
                '}';
    }
}
