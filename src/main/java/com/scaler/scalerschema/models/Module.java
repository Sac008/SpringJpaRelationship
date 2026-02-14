package com.scaler.scalerschema.models;

import jakarta.persistence.Entity;

import java.util.List;

@Entity
public class Module extends BaseModel {

    private String name;

    private List<Student> enrolledStudents;
}
