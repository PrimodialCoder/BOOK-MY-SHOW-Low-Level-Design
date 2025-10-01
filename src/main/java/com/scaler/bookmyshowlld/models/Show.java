package com.scaler.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity(name = "shows")
public class Show extends BaseModel{
//    one show is for one movie and movie can be played in multiple show(M: 1)
    @ManyToOne
    private Movie movie;
    private Date startTime;
    private int duration;
//    one show can be played on one screen, one screen can have multiple shows(M:1)
    @ManyToOne
    private Screen screen;

    @OneToMany
    private List<ShowSeat> showSeats;
    // for a particular show what is the status of the seats
    @OneToMany
    private List<ShowSeatType> showSeatTypes; // for a particular show what are the seat types available
}
//Show - ShowSeatType
//1 - m
//1 - 1
