package com.scaler.bookmyshowlld.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
@Getter
@Setter
@Entity
public class Booking extends BaseModel{

    private double amount;
//    1 : 1
//    B : U
//    M : 1
    @ManyToOne
    private User bookedBy;
    //    1 : M
//    B : P
//    1 : 1
    @OneToMany
    private List<Payment> payments;
    private Date bookingDate;

    @Enumerated(value = EnumType.STRING)//ordinal means 0,1,2 mapped to the strings which we have in enum problem with ordinal is if we change the order of enum in enum class then it will create problem so better to use string
    private BookingStatus bookingStatus;

    @OneToMany
    private List<ShowSeat> showSeats;
//    1 B : M showSeat
//    1 ShowSeat : 1
//    private Show sho
//    w;

}
//From booking how can we extract the exact seat number?
// traverse in the show seat list and for every showseat we get the seat number from seat as showSeat has seat we need to apply check to showSeatStatus to be confirmed
//so it is better to have show in showSeat class

