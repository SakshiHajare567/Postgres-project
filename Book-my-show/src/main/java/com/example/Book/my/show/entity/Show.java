package com.example.Book.my.show.entity;

import com.example.Book.my.show.enums.ShowType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name="shows")
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="ShowType")
    @Enumerated(value = EnumType.STRING)
    private ShowType showType;//2d,3d

    @Column(name="ShowDate")
    private LocalDate ShowDate ;

    @Column(name="ShowTime")
    private LocalTime ShowTime ;

    @Column(name = "CreatedOn")
    @CreationTimestamp
    private Date CreatedOn ;

    @Column(name="UpdatedON")
    @UpdateTimestamp
    private Date UpdatedON ;

    @Column(name="is_deleted", nullable = false)
    private boolean isDeleted = false;

    //show :parent connect to show seat
    @OneToMany(mappedBy = "show", cascade = CascadeType.ALL)
    private List<ShowSeat> showSeatList = new ArrayList<>();


    // parent class(movie)and joint to child class(show)

    @ManyToOne
    @JoinColumn(name="movie_id",nullable = false)
    private Movie movie ;

// parent class(theater)and joint to child class(show)
    @ManyToOne
    @JoinColumn(name="theater_id",nullable = false)
    private Theater theater ;

    //parent class(ShowEntity) and This is child class(TicketEntity)
   @OneToMany(mappedBy = "show",cascade = CascadeType.ALL)
   List<Ticket>listOfBookedTickets=new ArrayList<>();


    public Show() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ShowType getShowType() {
        return showType;
    }

    public void setShowType(ShowType showType) {
        this.showType = showType;
    }

    public LocalDate getShowDate() {
        return ShowDate;
    }

    public void setShowDate(LocalDate showDate) {
        ShowDate = showDate;
    }

    public LocalTime getShowTime() {
        return ShowTime;
    }

    public void setShowTime(LocalTime showTime) {
        ShowTime = showTime;
    }

    public Date getCreatedOn() {
        return CreatedOn;
    }

    public void setCreatedOn(Date createdOn) {
        CreatedOn = createdOn;
    }

    public Date getUpdatedON() {
        return UpdatedON;
    }

    public void setUpdatedON(Date updatedON) {


        UpdatedON = updatedON;
    }

    public List<ShowSeat> getShowSeatList() {
        return showSeatList;
    }

    public void setShowSeatList(List<ShowSeat> showSeatList) {
        this.showSeatList = showSeatList;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Theater getTheater() {
        return theater;
    }

    public void setTheater(Theater theater) {
        this.theater = theater;
    }

    public List<Ticket> getListOfBookedTickets() {
        return listOfBookedTickets;
    }

    public void setListOfBookedTickets(List<Ticket> listOfBookedTickets) {
        this.listOfBookedTickets = listOfBookedTickets;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }
}
