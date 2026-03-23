
package com.example.Book.my.show.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Entity
@Table(name = "Theater")
public class Theater {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;

    @Column(name="TheaterName")
    private String name ;

    @Column(name = "TheaterLocation")
    private String location ;

    @CreationTimestamp
    @Column(name = "created_Date")
    private Date createdDate ;

    @UpdateTimestamp
    @Column(name = "updated_Date")
    private Date updatedDate ;

    @Column(name="isDeleted")
    private boolean isDeleted ;

//this is a parent class and child class theaterSet
    @OneToMany(mappedBy = "theater",cascade = CascadeType.ALL)
    List<TheaterSeat>theaterSeatList=new ArrayList<>();

    // parent class(theater)and joint to child class(show)
    @OneToMany(mappedBy = "theater" , cascade = CascadeType.ALL)
    List<Show>showList=new ArrayList<>();

    public Theater() {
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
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

    public List<TheaterSeat> getTheaterSeatList() {
        return theaterSeatList;
    }

    public void setTheaterSeatList(List<TheaterSeat> theaterSeatList) {
        this.theaterSeatList = theaterSeatList;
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

