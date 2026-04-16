package com.example.medi_app;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import java.util.List;

public interface ApiService {

    // --- Public Routes ---
    @GET("/")
    Call<Object> pingServer();

    @POST("/api/v1/users/register")
    Call<Object> registerUser(@Body Object registrationData);

    @POST("/api/v1/users/login")
    Call<Object> loginUser(@Body Object loginData);

    // --- Protected Routes (Requires "Authorization: Bearer <token>") ---

    @POST("/api/v1/users/logout")
    Call<Object> logoutUser(@Header("Authorization") String token);

    @POST("/api/v1/users/add/medicines")
    Call<Object> addMedicine(@Header("Authorization") String token, @Body Object medicineData);

    @DELETE("/api/v1/users/del/medicines/{medicineId}")
    Call<Object> deleteMedicine(@Header("Authorization") String token, @Path("medicineId") String medicineId);

    @POST("/api/v1/users/api/medicines/mark-dose")
    Call<Object> markDose(@Header("Authorization") String token, @Body Object doseData);

    @POST("/api/v1/users/logsdata")
    Call<Object> submitLogs(@Header("Authorization") String token, @Body Object logData);
}