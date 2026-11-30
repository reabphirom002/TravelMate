package com.example.travelmate.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.example.travelmate.model.UserEntity;

@Database(entities = {UserEntity.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract UserDao userDao();
}