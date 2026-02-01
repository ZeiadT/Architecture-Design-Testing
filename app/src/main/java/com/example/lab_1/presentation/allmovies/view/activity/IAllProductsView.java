package com.example.lab_1.presentation.allmovies.view.activity;

import com.example.lab_1.data.dto.ProductDTO;

import java.util.List;

public interface IAllProductsView {
    void showLoadingIndicator();
    void hideLoadingIndicator();
    void onProductsLoaded(List<ProductDTO> products);
    void onFailure(String errMsg);
}
