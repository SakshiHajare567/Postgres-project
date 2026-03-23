package com.example.Book.my.show.dto.requestDto;

import com.example.Book.my.show.enums.Genre;
import com.example.Book.my.show.enums.Language;

public class MovieRequestDto {

    private String name;
    private Genre genre;
    private Language language;
    private double rating;
    private int duration;

    public MovieRequestDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
