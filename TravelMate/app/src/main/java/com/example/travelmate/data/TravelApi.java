package com.example.travelmate.data;

import com.example.travelmate.model.ApiResponse;
import com.example.travelmate.model.PopularDomain;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface TravelApi {
    @FormUrlEncoded
    @POST("register.php")
    Call<ApiResponse> register(@Field("name") String name, @Field("email") String email, @Field("password") String password);

    @FormUrlEncoded
    @POST("login.php")
    Call<ApiResponse> login(@Field("email") String email, @Field("password") String password);

    @GET("get_places.php")
    Call<List<PopularDomain>> getPlaces();

    @FormUrlEncoded
    @POST("update_profile_pic.php")
    Call<ApiResponse> uploadImage(
            @Field("image") String image,
            @Field("name") String name,
            @Field("email") String email
    );

    // 👉 បន្ថែមថ្មី៖ Update User Info
    @FormUrlEncoded
    @POST("update_user.php")
    Call<ApiResponse> updateUser(
            @Field("id") int id,
            @Field("name") String name,
            @Field("password") String password
    );

    // 👉 បន្ថែមថ្មី៖ ឆែក Password ចាស់
    @FormUrlEncoded
    @POST("check_old_password.php")
    Call<ApiResponse> checkOldPassword(
            @Field("id") int id,
            @Field("old_password") String oldPassword);

    @FormUrlEncoded
    @POST("update_name.php")
    Call<ApiResponse> updateName(
            @Field("id") int id,
            @Field("name") String name
    );

    // 👉 បន្ថែមថ្មី៖ Delete User
    @FormUrlEncoded
    @POST("delete_user.php")
    Call<ApiResponse> deleteUser(
            @Field("email") String email
    );
}