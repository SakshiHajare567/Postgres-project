package com.example.Book.my.show.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name="id")
    private int id ;

    @Column(name = "name")
    private String name ;

    @Column(name = "age")
    private int age ;

    @Column(name = "mobNo")
    private String mobNo ;

    @Column(name="email" )
    private String email ;

    @CreationTimestamp
    @Column(name = "createdDate")
    private Date createdDate ;

    @UpdateTimestamp
    @Column(name = "updatedDate")
    private Date updatedDate ;

    @Column(name="isDeleted")
    private boolean isDeleted ;

    @Column(name="passWord")
    private String passWord ;

//parent class(userEntity) and This is child class(ticketEntity)
    @OneToMany(mappedBy = "user" , cascade = CascadeType.ALL)
    List<Ticket>bookedTickets=new ArrayList<>();

    public User() {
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMobNo() {
        return mobNo;
    }

    public void setMobNo(String mobNo) {
        this.mobNo = mobNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {

        isDeleted = deleted;
    }

    public List<Ticket> getBookedTickets() {
        return bookedTickets;
    }

    public void setBookedTickets(List<Ticket> bookedTickets) {

        this.bookedTickets = bookedTickets;
    }

    public String getPassWord() {
        return passWord;
    }


}
