package com.example.lab_1.data.repo;

import androidx.lifecycle.LiveData;

import com.example.lab_1.data.dto.ProductDTO;

import java.util.List;

public interface IFavouriteRepo {
    LiveData<List<ProductDTO>> getAllFavourites();
    void addFavourite(ProductDTO product);
    void removeFavourite(ProductDTO product);
}
