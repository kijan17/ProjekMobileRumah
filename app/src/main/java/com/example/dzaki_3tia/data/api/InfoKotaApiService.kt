package com.example.dzaki_3tia.data.api

import com.example.dzaki_3tia.data.model.InfoKota
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query

interface InfoKotaApiService {

    @Headers("Accept-Profile: mobile")
    @GET("info_kota")
    suspend fun getInfo(
        @Header("apikey") apiKey: String,
        @Query("select") columns: String = "*",
        @Query("order") order: String = "id.desc"
    ): List<InfoKota>

    @Headers("Content-Profile: mobile")
    @POST("info_kota")
    suspend fun addInfo(
        @Header("apikey") apiKey: String,
        @Body body: Map<String, String>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @PATCH("info_kota")
    suspend fun editInfo(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String,
        @Body body: Map<String, String>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @DELETE("info_kota")
    suspend fun deleteInfo(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String
    ): Response<Unit>
}