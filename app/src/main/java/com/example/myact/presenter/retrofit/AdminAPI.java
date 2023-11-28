package com.example.myact.presenter.retrofit;

import com.example.myact.model.Amministratore;

import org.intellij.lang.annotations.RegExp;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface AdminAPI {


    @POST("/amministratore/check")
    Call<Map> checkUsernameAndPassword(@Body Amministratore amministratore);

    @PUT("/amministratore/add")
    Call <Map> aggiungiAmministratore(@Body Amministratore amministratore);

    @PUT("/updateAdmin")
    Call <Amministratore> modificaAmministratore(@Body Amministratore amministratore);

}
