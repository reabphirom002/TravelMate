package com.example.travelmate.model;

public class CategoryDomain {
    private String title;
    private String picPath; // ឈ្មោះរូបភាពនៅក្នុង Drawable (ឧ. "cat_mountain")

    public CategoryDomain(String title, String picPath) {
        this.title = title;
        this.picPath = picPath;
    }

    // Getters (សម្រាប់ Adapter ហៅប្រើ)
    public String getTitle() {
        return title;
    }

    public String getPicPath() {
        return picPath;
    }
}