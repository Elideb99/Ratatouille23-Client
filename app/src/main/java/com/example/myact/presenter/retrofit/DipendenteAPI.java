package com.example.myact.presenter.retrofit;

import android.content.Intent;

import com.example.myact.model.Amministratore;
import com.example.myact.model.Dipendente;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface DipendenteAPI {

    @GET("/dipendente/get-all")
    Call <List<Dipendente>> visualizzaTuttiDipendenti();

    @POST("/dipendente/check/{incaricoDipendente}")
    Call<Map> checkEmailAndPassword(@Body Dipendente dipendente,@Path("incaricoDipendente") String incaricoDipendente);

    @PUT("/updateDipendente")
    Call<Dipendente> updateDipendente(@Body Dipendente dipendente);

    @PATCH("/eliminaby/{emailDipendente}")
    Call<ResponseBody> eliminaDipendente(@Path("emailDipendente") String emailDipendente);

    @POST("/amministratore/dipendente")
    Call<Dipendente> inserisciDipendente(@Body Dipendente dipendente);


}
