package com.example.dzaki_3tia.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Akhiri BASE_URL dengan garis miring (/rest/v1/)
    const val BASE_URL = "https://wfczcguivhpqncrepbjw.supabase.co/rest/v1/"

    // GANTI dengan Publishable Key lengkap milikmu (awalan sb_publishable_...)
    const val API_KEY = "sb_publishable_Kls10nQ4J-Uc2hxoshP3bA_8LRYeZVN"

    val service: InfoKotaApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(InfoKotaApiService::class.java)
    }
}