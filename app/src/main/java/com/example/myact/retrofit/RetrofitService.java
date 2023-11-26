package com.example.myact.retrofit;


import com.google.gson.Gson;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitService {

    private static Retrofit retrofit;
    private static final String BASE_URL = "http://100.102.8.225:8080";

    public static Retrofit getInstance() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create()) // Utilizza il convertitore Gson
                    .build();
        }
        return retrofit;
    }

    /*private static Retrofit retrofit;

    public RetrofitService()
    {
        initializeRetrofit();
    }

    private void initializeRetrofit()
    {
        retrofit= new Retrofit.Builder().baseUrl("http://192.168.0.2:8080")
                .addConverterFactory(GsonConverterFactory.create(new Gson()))
                .build();
    }

    // ho cambiato static
    public static Retrofit getRetrofit()
    {
        return retrofit;
    }

    public static AdminAPI getService()
    {
        AdminAPI adminAPI= getRetrofit().create(AdminAPI.class);

        return adminAPI;
    }
*/





}
