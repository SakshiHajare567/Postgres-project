package com.example.Book.my.show.dto.responseDto;

import com.example.Book.my.show.enums.ShowType;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;

public class ShowResponseDto {

    private int id;
    private ShowType showType;
    private LocalDate showDate;
    private LocalTime showTime;
    private Date createdOn;
    private Date updatedOn;

    public ShowResponseDto() {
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

    public Date getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(Date createdOn) {
        this.createdOn = createdOn;
    }

    public Date getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(Date updatedOn) {
        this.updatedOn = updatedOn;
    }
}
