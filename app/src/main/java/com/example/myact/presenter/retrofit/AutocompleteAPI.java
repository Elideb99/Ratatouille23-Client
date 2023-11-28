package com.example.myact.presenter.retrofit;


import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface AutocompleteAPI {

    @GET("/autocomplete")
    Call<List<String>> autocomplete();

}
