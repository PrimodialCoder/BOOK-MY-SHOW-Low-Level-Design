package com.scaler.bookmyshowlld.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
/*
first of all the screen is a physical existence so we have to make the models in such a way that we can store the physical details of the screen
like its name, its seats, its theatre, its features, its dimensions
so a theater has list of screens
and every screen has a list of seats
seat model is also a physical existence
so we have to map seat with screen

thats why may be all seats are stored in database but for a particular screen we will have to query the database to get the seats which are mapped with that screen

 */
@Entity
public class Screen extends BaseModel{
    private String name;
//    Screen : Seat(1:M)(One screen can have multiple seats but one seat is in only one screen)
    @OneToMany
    @JoinColumn(name = "screen_id")
    private List<Seat> seats;
//    Screen : Theater(M : 1)(One theater can have multiple screens but one screen is in only one theater)
    @ManyToOne
    private Theatre theatre;
    @Enumerated(EnumType.STRING)
    @ElementCollection
    private List<Feature> features;
    private int dimensionX;
    private int dimensionY;

}
