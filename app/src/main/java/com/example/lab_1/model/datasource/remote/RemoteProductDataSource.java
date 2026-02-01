package com.example.lab_1.model.datasource.remote;

import com.example.lab_1.model.dto.ProductsResponseDTO;

import retrofit2.Call;
import retrofit2.http.GET;

public interface RemoteProductDataSource {
    @GET("products")
    Call<ProductsResponseDTO> getAllProducts();
}
