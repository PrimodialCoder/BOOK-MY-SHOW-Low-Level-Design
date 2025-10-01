package com.scaler.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name = "users") // because user is a reserved keyword in sql
public class User extends BaseModel{
    private String userName;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
//    1 : M
//    U : B
//    1 : 1
//    one user can have multiple bookings but one booking is associated with only one user
    @OneToMany
    private List<Booking> bookings;
}

//ORM
//O: Object, R: Relation, M: Mapping
//Hibernate : it has all the queries in it object to relation or relation to object

//phone pay problem
//phone pay -> yesbank
//springboot -> connecting to hibernate
// hibernate is a library
// JPA

//PhonePe -> BankApi <- yesbank
//SB -> jpa <- hibernate
//something like adapter pattern



