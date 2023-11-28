package com.example.myact.presenter.retrofit;

import com.example.myact.model.MenuSup;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface MenuSupAPI {

    @GET("/menu/get-all")
    Call<List<MenuSup>> visualizzaMenu();

    @PATCH("/menu/delete/{idMenu}")
    Call<ResponseBody> delete(@Path("idMenu") int idMenu);

    @GET("/getmapping")
    Call<List<String>> getMapping();

    @POST("/menu/save")
    Call<MenuSup> save(@Body MenuSup menuSup);
}
