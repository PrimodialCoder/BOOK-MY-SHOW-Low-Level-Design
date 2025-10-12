package com.scaler.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
/*
seat is also a physical existence
it has a name, seat number, row and column
basically the db will have seat informations in seat table but that seats will be mapped with screen

 */
@Entity
public class Seat extends BaseModel{
    private String name;
    private String seatNumber;
    private int rowVal;
    private int columnVal;
//    Seat : SeatType(M : 1)(One seat type can have multiple seats but one seat is of only one seat type)
    @ManyToOne
    private SeatType seatType;
//    Seat : Screen(M : 1)(One screen can have multiple seats but one seat belongs to only one screen)
    @ManyToOne
    private Screen screen;
}
