package com.luta.interfaces;

import com.google.gson.JsonElement;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.UserModel;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

public interface ApiInterface {

    @POST
    Call<JsonElement> serviceCall(@Url String url, @Header("Accesstoken") String authToken);

    @POST
    Call<JsonElement> serviceCall(@Url String url, UserModel userModel);

    @GET
    Call<JsonElement> getserviceCall(@Url String url, @Header("Accesstoken") String authToken);

    @POST
    Call<JsonElement> postAirConditionAudit(@Url String url, AirConditionAuditModel addAirConditionAudit);
}