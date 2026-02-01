package com.example.lab_1.core.rest_client;

import android.util.Log;

import java.io.File;

import okhttp3.Cache;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public enum RetrofitFactory {

    INSTANCE;

    private static final  String BASE_URL = "https://dummyjson.com/";

    private  File cacheDir = null;

    private Retrofit instance = null;

    public void setCacheDir(File cacheDir){
        this.cacheDir = cacheDir;
    }

    public synchronized Retrofit get(){
        if(instance != null) return instance;

        Cache cache = null;
        if(cacheDir != null){
            cache = new Cache( cacheDir, 10485760); //10 mb
        }
        Log.d("ENUM SINGLETON", "get: ");

        OkHttpClient client = new OkHttpClient()
                .newBuilder()
                .cache(cache)
                .build();

        Retrofit.Builder builder = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create());

        instance = builder.build();
        return instance;
    }
}
