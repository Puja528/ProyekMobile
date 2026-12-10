package com.example.pujaerista_3tib.data.remote

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SupabaseClient {

    const val SUPABASE_URL = "https://kfmggaokrlkopyziekby.supabase.co/"
    private const val SUPABASE_ANON_KEY = "sb_publishable_vyrd-BdUBm1um_f-d7yVsA_kEtDMUAp"

    private val authInterceptor = Interceptor { chain ->
        val request = chain.request().newBuilder()
            .addHeader("apikey", SUPABASE_ANON_KEY)
            .addHeader("Authorization", "Bearer $SUPABASE_ANON_KEY")
            .addHeader("Accept-Profile", "mobile")
            .addHeader("Content-Profile", "mobile")
            .build()
        chain.proceed(request)
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .build()

    val api: SupabaseAPIService by lazy {
        Retrofit.Builder()
            .baseUrl(SUPABASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SupabaseAPIService::class.java)
    }

    fun getPublicImageUrl(fileName: String): String {
        return "${SUPABASE_URL}storage/v1/object/public/karya-images/$fileName"
    }
}