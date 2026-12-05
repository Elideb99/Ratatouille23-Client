package com.example.myact.presenter.retrofit;

import com.example.myact.BuildConfig;

import com.example.myact.BuildConfig;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public interface BaseEndPoint {

    String BASE_URL = BuildConfig.API_BASE_URL;

    Retrofit retrofit = new Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build();

}
