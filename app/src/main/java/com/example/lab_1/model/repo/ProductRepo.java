package com.example.lab_1.model.repo;


import android.util.Log;

import androidx.annotation.NonNull;

import com.example.lab_1.controller.repo.IProductRepo;
import com.example.lab_1.core.rest_client.RetrofitFactory;
import com.example.lab_1.model.datasource.remote.RemoteProductDataSource;
import com.example.lab_1.model.dto.ProductDTO;
import com.example.lab_1.model.dto.ProductsResponseDTO;
import com.example.lab_1.view.all_movies.OnLoadProducts;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class ProductRepo implements IProductRepo {
    private static final String TAG = "ProductRepo";
    private final RemoteProductDataSource datasource;

    public ProductRepo() {
        Retrofit retrofit = RetrofitFactory.INSTANCE.get();
        datasource = retrofit.create(RemoteProductDataSource.class);
    }

    public void getAllProducts(OnLoadProducts onResponse) {
        Call<ProductsResponseDTO> call = datasource.getAllProducts();

        call.enqueue(
                new Callback<>() {
                    @Override
                    public void onResponse(@NonNull Call<ProductsResponseDTO> call, @NonNull Response<ProductsResponseDTO> response) {

                        if (response.code() == 200 && response.body() != null) {
                            ArrayList<ProductDTO> products = response.body().getProducts();
                            onResponse.onSuccess(products);
                            return;
                        }


                        Log.d(TAG, "getAllProducts - onResponse: " + response.code() + " - " + response.message());
                        onResponse.onFailure(response.message());
                    }

                    @Override
                    public void onFailure(@NonNull Call<ProductsResponseDTO> call, @NonNull Throwable t) {

                        Log.d(TAG, "getAllProducts - onFailure: " + t.getMessage());
                        onResponse.onFailure(t.getMessage());
                    }
                }
        );

    }
}
