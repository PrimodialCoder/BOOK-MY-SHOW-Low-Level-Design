package com.scaler.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
/*
This is theatre model which will be used to store all the theatres in the system
it has a list of screens which means how many screens are there in the theatre
and a list of movies which means what movies are been played in the theatre

there is on thing I need to know the movie is live for some dates so user will be able to book tickets for those dates only
why we are not saving date in this
bascially theater has dynamic movies date so who will be changing the date movie data in the system
this is a task of admin so i think whenever user picks a theater and date of his booking the list of movies will be fetched from the system will be consistent always!!!
so there is no need of date in the theatre model
 */
public class Theatre extends BaseModel{
    private String name;
    private String address;
//    private List<Screen> screens;


    @ManyToMany
    private List<Movie> movies;
    //should we keep movies here?
    //yes because when user selects a theater he should be able to see the list of movies in that theater
    //and then he will select the movie and then he will select the show
    //so there is one controller which sends the list of movies for that theater to the view layer
    //One more question since this is a physical entity, so functional properties should be there or not?
    // the answer is yes but
    @ManyToOne
    private Region region;
}

//1 : M
//T : M
//M : 1