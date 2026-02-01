package com.example.lab_1.presentation.allmovies.presenter;

import com.example.lab_1.data.dto.ProductDTO;

public interface IAllProductPresenter {
    void getAllProducts();
    void addProductToFavourites(ProductDTO product);
}
