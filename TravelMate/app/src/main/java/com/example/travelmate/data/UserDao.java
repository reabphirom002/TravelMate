package com.example.travelmate.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.travelmate.model.UserEntity;

@Dao
public interface UserDao {

    @Insert
    void register(UserEntity user);

    @Query("SELECT * FROM user_table WHERE email = :email AND password = :password LIMIT 1")
    UserEntity login(String email, String password);

    @Query("UPDATE user_table SET name = :name, password = :password WHERE id = :id")
    void updateUser(int id, String name, String password);

    @Query("UPDATE user_table SET password = :newPassword WHERE email = :email")
    void updatePassword(String email, String newPassword);

    // 👉 បន្ថែម Method លុបតាម Email ត្រង់នេះ
    @Query("DELETE FROM user_table WHERE email = :email")
    void deleteUserByEmail(String email);
}