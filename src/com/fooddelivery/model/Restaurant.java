package com.fooddelivery.model;

public class Restaurant {
    private int id;
    private String name;
    private String category;
    private String address;
    private double rating;

    public Restaurant() {}

    public Restaurant(int id, String name, String category, String address, double rating) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.address = address;
        this.rating = rating;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    @Override
    public String toString() {
        return String.format("[%d] %s (%s) - Rating: %.1f", id, name, category, rating);
    }
}
