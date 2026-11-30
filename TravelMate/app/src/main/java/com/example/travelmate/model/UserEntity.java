package com.example.travelmate.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;

@Entity(tableName = "user_table") // ទុក Room ដដែលសម្រាប់ Cache
public class UserEntity {

    @PrimaryKey(autoGenerate = true)
    @SerializedName("id") // 👉 ត្រូវនឹង id ក្នុង MySQL
    public int id;

    @SerializedName("name")
    public String name;

    @SerializedName("email")
    public String email;

    @SerializedName("password")
    public String password;

    // Empty Constructor (សម្រាប់ Firebase/Retrofit)
    public UserEntity() {}

    public UserEntity(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
    @SerializedName("image_url") // 👉 ត្រូវឱ្យដូចឈ្មោះ Column ក្នុង Database
    public String image_url;
}