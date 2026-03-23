package com.example.moviedatabase;
public class Movie {
    private String title;
    private String year;
    private String genre;
    private String poster;

    public Movie(String title, String year, String genre, String poster) {
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.poster = poster;
    }

    public String getTitle() {
        return title != null ? title : "Unknown Title";
    }

    public String getYear() {
        return year != null ? year : "Unknown Year";
    }

    public String getGenre() {
        return genre != null ? genre : "Unknown Genre";
    }

    public String getPoster() {
        return poster;
    }
}