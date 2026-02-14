package com.scaler.scalerschema.models;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;

import java.util.Date;

@Entity
public class ModuleExam extends BaseModel {

    @ManyToOne
    private Module module;  //     ModuleExam    :              Module
                            //         1 -----> associatedTo ----> 1
                            //         M <------ associatedTo <----1

    @ManyToOne
    private Exam exam;     //     ModuleExam    :               Exam
                           //         1 -----> associatedTo ----> 1
                           //         M <------ associatedTo <----1

    private Date examDate;
}
