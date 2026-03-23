package com.example.Book.my.show.entity;

import com.example.Book.my.show.enums.SeatType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity
@Table(name="TheaterSeat")
public class TheaterSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="TheaterSeatNo.")
    private String seatNo ;

    @Column(name="TheaterSeatType")
    @Enumerated(value = EnumType.STRING)
    private SeatType seatType;

    @CreationTimestamp
    @Column(name = "created_Date")
    private Date createdDate ;

    @UpdateTimestamp
    @Column(name = "updated_Date")
    private Date updatedDate ;


    //child:theater seat and parent : theater
    @ManyToOne
    @JoinColumn
    private Theater theater ;



    public TheaterSeat() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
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

    public Theater getTheater() {
        return theater;
    }

    public void setTheater(Theater theater) {
        this.theater = theater;
    }
}
