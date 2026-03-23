package com.example.Book.my.show.dto.requestDto;

import com.example.Book.my.show.enums.SeatType;

import java.sql.Date;

public class ShowSeatRequestDto {
    private boolean isBooked;
    private int price;
    private String seatNo;
    private SeatType seatType;
    private Date bookedAt;

    public ShowSeatRequestDto() {
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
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

    public Date getBookedAt() {
        return bookedAt;
    }

    public void setBookedAt(Date bookedAt) {
        this.bookedAt = bookedAt;
    }
}
