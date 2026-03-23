package com.example.Book.my.show.entity;

import com.example.Book.my.show.enums.Genre;
import com.example.Book.my.show.enums.Language;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name="movies")
public class Movie {

    @Column(name = "id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;

    @Column(name = "movie_name")
    private String name ;

    @Column(name = "genre")
    @Enumerated(value = EnumType.STRING)
    private Genre genre ; //type of movie action , comedy

    @Column(name="language")
    @Enumerated(value = EnumType.STRING)
    private Language language ;

    @Column(name = "movie_rating")
    private double rating ;

    @Column(name = "movie_duration")
    private int duration ;

    @CreationTimestamp
    @Column(name = "created_Date")
    private Date createdDate ;

    @UpdateTimestamp
    @Column(name = "updated_Date")
    private Date updatedDate ;

    @Column(name="isDeleted")
    private boolean isDeleted ;


    //This is parent class(movie)and joint to child class(show)
//    @OneToMany(mappedBy = "movie" , cascade = CascadeType.ALL)
//    List<Show> showList=new ArrayList<>();

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Show> showList = new ArrayList<>();


    public Movie() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Date updatedDate) {

        this.updatedDate = updatedDate;
    }

    public List<Show> getShowList() {
        return showList;
    }

    public void setShowList(List<Show> showList) {

        this.showList = showList;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }
}
