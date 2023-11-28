package com.example.myact.presenter.retrofit;

import com.example.myact.model.Conto;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ContoAPI {


    @POST("/confermaconto/{tavolo}/{dataconto}")
    Call<Conto> returnconto(@Path("tavolo") String tavolo, @Path("dataconto") String dataconto);

    @GET("/incassocomplessivo/{dataconto}")
   Call<Float> returnincassocomplessivo(@Path("dataconto") String dataconto);

    @GET("/incassomedio/{dataconto}")
    Call<Float> returnincassomedio(@Path("dataconto") String dataconto);

    @GET("/returnlist")
    Call<List<Float>> returnlist();

}
