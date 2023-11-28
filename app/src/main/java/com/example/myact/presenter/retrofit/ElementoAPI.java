package com.example.myact.presenter.retrofit;

import com.example.myact.model.Amministratore;
import com.example.myact.model.CategoriaPiatto;
import com.example.myact.model.Elemento;
import com.example.myact.model.ElementoTradotto;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ElementoAPI {


   @GET("/elemento/{categoria}")
    Call<List<Elemento>> visualizzaElementoByCategoria(@Path("categoria") CategoriaPiatto categoriaPiatto);

    @POST("/elemento/save/{nomeMenu}")
    Call<Elemento> aggiungiElemento(@Body Elemento elemento,@Path("nomeMenu") String nomeMenu);

    @PUT("/updateElemento")
    Call<Elemento> updateElemento(@Body Elemento elemento);


    @PATCH("/elemento/delete/{nome}")
    Call<ResponseBody> eliminaElemento(@Body Elemento elemento);

    @GET("/elemento/tradotto/{categoriaPiatto}")
    Call<List<ElementoTradotto>> visualizzaElementoByLingua(@Path("categoriaPiatto") CategoriaPiatto categoriaPiatto);


}
