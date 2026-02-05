package com.example.myaichat.di

import android.util.Log
import dagger.Provides
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject


class AuthInterceptor @Inject constructor() : Interceptor {
    override fun intercept (chain: Interceptor.Chain): Response {
        val newRequest = chain.request().newBuilder()
            .addHeader(
                "Authorization",
                "Bearer sk-..........."
            )
            .addHeader("Content-Type", "application/json")
            .build()

        return chain.proceed(newRequest)
    }
}