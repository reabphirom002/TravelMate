package com.example.travelmate.model;

import com.google.gson.annotations.SerializedName;

public class ApiResponse {

    @SerializedName("success")
    public boolean success;

    @SerializedName("message")
    public String message;

    @SerializedName("user") // សម្រាប់ Login (PHP បោះ user object មក)
    public UserEntity user;
}