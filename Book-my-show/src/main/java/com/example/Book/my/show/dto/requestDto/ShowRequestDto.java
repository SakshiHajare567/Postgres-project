package com.example.Book.my.show.dto.requestDto;

import com.example.Book.my.show.enums.ShowType;

import java.time.LocalDate;
import java.time.LocalTime;

public class ShowRequestDto {
    private ShowType showType;
    private LocalDate showDate;
    private LocalTime showTime;

    private int movieId;
    private int theaterId;

    private int classicSeatPrice;
    private int premiumSeatPrice;

    public ShowRequestDto() {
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

    public int getClassicSeatPrice() {
        return classicSeatPrice;
    }

    public void setClassicSeatPrice(int classicSeatPrice) {
        this.classicSeatPrice = classicSeatPrice;
    }

    public int getPremiumSeatPrice() {
        return premiumSeatPrice;
    }

    public void setPremiumSeatPrice(int premiumSeatPrice) {
        this.premiumSeatPrice = premiumSeatPrice;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(int theaterId) {
        this.theaterId = theaterId;
    }
}
