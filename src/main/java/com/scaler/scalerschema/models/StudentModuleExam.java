package com.scaler.scalerschema.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class StudentModuleExam extends BaseModel {

    @ManyToOne
    private Student student;

    @ManyToOne
    private ModuleExam moduleExam;

    private int marks;
}

// SME         :               S
// 1 ---> is associated to --> 1
// M <--- is associated to <-- 1

// So StudentModuleExam has M : 1 relationship with Student.

// SME          :                    ME
//  1 ---->  can be associated to --> 1
//  M <----  can be associated to <-- 1

// So StudentModuleExam has M : 1 relationship with ModuleExam.
