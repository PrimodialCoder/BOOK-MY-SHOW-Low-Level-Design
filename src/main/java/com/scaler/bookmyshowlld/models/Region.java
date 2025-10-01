package com.scaler.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
/*
This is region model which will be used to store all the regions in the system
it has a list of theatres
basically region is a city
and a city has many movie halls/theaters
when user selects a city then he can see all the theatres in that city
so there is one controller which sends the list of theatres for that city to the view layer
 */
public class Region extends BaseModel{
    private String name;
    @OneToMany
    private List<Theatre> theatreList;
}
//1:M(one region can have multiple theatres)
//Region : Theater(1:M)
//1:1(one Threater is in only one region)