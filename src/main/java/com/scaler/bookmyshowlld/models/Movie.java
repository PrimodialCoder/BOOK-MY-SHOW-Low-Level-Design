package com.scaler.bookmyshowlld.models;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Movie extends BaseModel{
    //has only enums
    private String title;
    private String director;
    private String genre;
    private String year;

    @ElementCollection//Movie - String
    private List<String> actors;

    @Enumerated(value = EnumType.STRING)
    @ElementCollection
    private List<Language> languages;
    private Date releaseDate;
    private double Length;
}
