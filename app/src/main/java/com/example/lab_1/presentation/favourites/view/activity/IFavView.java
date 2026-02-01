package com.example.lab_1.presentation.favourites.view.activity;

import androidx.lifecycle.LiveData;

import com.example.lab_1.data.dto.ProductDTO;

import java.util.List;

public interface IFavView {
    void onFavouritesLoaded(LiveData<List<ProductDTO>> productDTOS);
    void onFailure(String errMsg);

    void showLoadingIndicator();
    void hideLoadingIndicator();

}
