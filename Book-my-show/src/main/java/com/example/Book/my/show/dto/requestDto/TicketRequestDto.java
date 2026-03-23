package com.example.Book.my.show.dto.requestDto;


import java.util.List;

public class TicketRequestDto {
    private int showId;
    private int userId;
    private List<String> seats;

    public TicketRequestDto() {
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public List<String> getSeats() {
        return seats;
    }

    public void setSeats(List<String> seats) {
        this.seats = seats;
    }
}
