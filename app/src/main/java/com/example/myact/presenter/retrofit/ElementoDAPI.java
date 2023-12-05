package com.example.myact.presenter.retrofit;

import com.example.myact.model.CategoriaPiatto;
import com.example.myact.model.ElementoDetails;
import com.example.myact.model.ElementoDetailsDTO;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ElementoDAPI {

    @POST("/elementod/save/{nome}")
    Call<ElementoDetails> aggiungiElementoDetails(@Body ElementoDetails elementoDetails, @Path("nome") String nome);

    @GET("/fk/{tavolo}")
    Call<List<ElementoDetailsDTO>> getElementoByfk(@Path("tavolo") String tavolo);

    @GET("/elementod/get-all")
    Call<List<ElementoDetails>> visualizzaElementod();

    @PATCH("/delete/{idElementod}")
    Call<ResponseBody> deleteElementoDetails(@Path("idElementod") int idElementod, @Body ElementoDetailsDTO patchData);

    @PATCH("/update/{idElementod}")
    Call<ResponseBody> modificaElementoDetails(@Path("idElementod") int idElementod, @Body ElementoDetailsDTO patchData);

    @GET("/filtraTavoloCategoria/{tavolo}/{categoriaPiatto}")
    Call<List<String>> filtraPerTavoloAndCategoria(@Path("tavolo") String tavolo, @Path("categoriaPiatto") CategoriaPiatto categoriaPiatto);

    @POST("/sommaconto/{tavolo}")
    Call<Float> sommaPrezziPerTavolo(@Path("tavolo") String tavolo);
}




