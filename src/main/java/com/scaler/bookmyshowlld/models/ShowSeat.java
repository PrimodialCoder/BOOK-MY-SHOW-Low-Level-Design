package com.scaler.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ShowSeat extends BaseModel{
    @ManyToOne
    private Show show;
    @ManyToOne
    private Seat seat;

    @Enumerated(EnumType.STRING)
    private  ShowSeatStatus showSeatStatus;
}
//1 show seat will have only one show
//1 show will have multiple show seats
//show 1 25b empty
//show 1 26A booked

//show 1 25b empty
//show 2 25b booked
//show 3 25b booked