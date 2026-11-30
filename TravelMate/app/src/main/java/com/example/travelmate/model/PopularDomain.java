package com.example.travelmate.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class PopularDomain implements Serializable {

    @SerializedName("id") // 👉 ឈ្មោះក្នុង MySQL
    private int id;

    @SerializedName("title")
    private String title;

    @SerializedName("location")
    private String location;

    @SerializedName("description")
    private String description;

    @SerializedName("price")
    private int price;

    @SerializedName("score")
    private double score;

    @SerializedName("pic") // ឈ្មោះរូបភាព (ឧ. "angkor")
    private String pic;

    // Constructor
    public PopularDomain(String title, String location, String description, int price, double score, String pic) {
        this.title = title;
        this.location = location;
        this.description = description;
        this.price = price;
        this.score = score;
        this.pic = pic;
    }

    // Getters
    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public int getPrice() { return price; }
    public double getScore() { return score; }
    public String getPic() { return pic; }
}