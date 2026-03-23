package com.example.Book.my.show.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;


@Entity
@Table(name="Ticket")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // or AUTO
    private int id;

    @Column(name="movie_Name")
    private String movieName;

    @Column(name="Show_Date")
    private LocalDate showDate;

    @Column(name="Show_Time")
    private LocalTime showTime;

    @Column(name="TotalAmount")
    private double totalAmount;

    @Column(name="Theater_Name")
    private String theaterName;

    @Column(name="bookedSeats")
    private String bookedSeats;

    @CreationTimestamp
    @Column(name = "createdDate")
    private Date createdDate ;

    @UpdateTimestamp
    @Column(name = "updatedDate")
    private Date updatedDate ;

    @Column(name = "isDeleted")
    private Boolean isDeleted = false;   // ✅ wrapper class


    // This is child class(TicketEntity)and parent class(ShowEntity)
    @ManyToOne
    @JoinColumn
    private Show show ;

    // This is child class(ticketEntity)and parent class(userEntity)
    @ManyToOne
    @JoinColumn(name="user_id",nullable = false)
    private User user ;




    public Ticket() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    public void setShowDate(LocalDate showDate) {
        this.showDate = showDate;
    }

    public LocalTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalTime showTime) {
        this.showTime = showTime;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getTheaterName() {
        return theaterName;
    }

    public void setTheaterName(String theaterName) {
        this.theaterName = theaterName;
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

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getBookedSeats() {
        return bookedSeats;
    }

    public void setBookedSeats(String bookedSeats) {

        this.bookedSeats = bookedSeats;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public Boolean getDeleted() {
        return isDeleted;
    }

    public void setDeleted(Boolean deleted) {
        isDeleted = deleted;
    }
}
