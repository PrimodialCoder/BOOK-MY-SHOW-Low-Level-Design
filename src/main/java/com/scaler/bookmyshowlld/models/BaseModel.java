package com.scaler.bookmyshowlld.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
//@Entity// but base model is not an entity
@MappedSuperclass// this is a mapped super class so not an entity
/*
 * Base Model for all the models
 */
public class BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private Date createdAt;
    private Date updatedAt;
}

//mark all models as entity
//complete all the cardinalities before next session