package com.example.lab_1.presentation.favourites.presenter;

import com.example.lab_1.data.dto.ProductDTO;

public interface IFavouritePresenter {
    void getAllFavourites();
    void removeFavourite(ProductDTO product);

}
