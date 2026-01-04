package com.example.taskmanager;

import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

// api endpoints
public interface ApiService {

    @POST("api/login/")
    Call<Map<String, String>> login(@Body Map<String, String> data);

    @GET("api/tasks/")
    Call<List<Map<String, Object>>> getTasks(
            @Header("Authorization") String token
    );

    @POST("api/tasks/")
    Call<Map<String, Object>> addTask(
            @Header("Authorization") String token,
            @Body Map<String, String> data
    );
}
