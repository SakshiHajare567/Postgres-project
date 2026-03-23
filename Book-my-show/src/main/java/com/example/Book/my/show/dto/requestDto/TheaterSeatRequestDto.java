package com.example.Book.my.show.dto.requestDto;

import com.example.Book.my.show.enums.SeatType;

public class TheaterSeatRequestDto {
    private String seatNo;
    private SeatType seatType;

    public TheaterSeatRequestDto() {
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
}
