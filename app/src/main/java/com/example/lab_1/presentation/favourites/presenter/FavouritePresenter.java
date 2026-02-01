package com.example.lab_1.presentation.favourites.presenter;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.lab_1.data.dto.ProductDTO;
import com.example.lab_1.data.repo.FavouriteRepo;
import com.example.lab_1.data.repo.IFavouriteRepo;
import com.example.lab_1.presentation.favourites.view.activity.IFavView;

import java.util.List;

public class FavouritePresenter implements IFavouritePresenter {

    IFavouriteRepo repo;
    IFavView view;
    Context context;
    LiveData<List<ProductDTO>> productsLiveData;

    public FavouritePresenter(Context context, IFavView view) {
        this.context = context;
        repo = new FavouriteRepo(context);
        this.view = view;
    }

    @Override
    public void getAllFavourites() {
        try {
            productsLiveData = repo.getAllFavourites();
            view.onFavouritesLoaded(productsLiveData);
        } catch (Exception ex) {
            view.onFailure(ex.getMessage());
        }
    }

    @Override
    public void removeFavourite(ProductDTO product) {
        try {
            repo.removeFavourite(product);
        } catch (Exception ex) {
            view.onFailure(ex.getMessage());
        }
    }
}
