package com.example.myact.presenter.retrofit;

import com.example.myact.model.Avvisi;

import java.util.List;
import java.util.Map;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface AvvisiAPI {

    @PUT("/avvisi/add")
    Call<Map> aggiungiAvviso(@Body Avvisi avvisi);

    @GET("/avvisi/get-all")
    Call<List<Avvisi>> visualizzaAvvisi();

    @PATCH("/avvisi/delete/{titoloAvvisi}")
    Call<ResponseBody> eliminaAvvisi(@Path("titoloAvvisi") String titoloAvvisi);




}
