package com.example.myact.presenter.retrofit;

import com.example.myact.model.Attivita;

import java.util.List;
import java.util.Map;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface AttivitaAPI {

    @PUT("/attivita/add")
    Call<Map> aggiungiAttivita(@Body Attivita attivita);

    @GET("/attivita/get-all")
    Call<List<Attivita>> visualizzaAttivita();

    @PATCH("/elimina/{nomeAttivita}")
    Call<ResponseBody> eliminaAttivita(@Path("nomeAttivita") String nomeAttivita);

    @PUT("/updateAct")
    Call<Attivita> modificaAttivita(@Body Attivita attivita);

}
