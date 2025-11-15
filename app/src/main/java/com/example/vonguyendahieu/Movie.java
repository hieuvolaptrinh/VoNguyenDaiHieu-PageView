package com.example.vonguyendahieu;

public class Movie {
    private String title;
    private int imageResource;
    private String description;
    private double rating;

    public Movie(String title, int imageResource, String description, double rating) {
        this.title = title;
        this.imageResource = imageResource;
        this.description = description;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public int getImageResource() {
        return imageResource;
    }

    public String getDescription() {
        return description;
    }

    public double getRating() {
        return rating;
    }
}

