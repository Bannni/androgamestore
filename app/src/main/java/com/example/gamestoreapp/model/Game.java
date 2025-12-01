package com.example.gamestoreapp.model;

import java.io.Serializable;

public class Game implements Serializable {
    private int id;
    private String title;
    private String description;
    private double price;
    private String genre;
    private double rating;
    private String imageUrl;

    // Constructors
    public Game() {
    }

    public Game(String title, String description, double price, String genre) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.genre = genre;
        this.rating = 0.0;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}