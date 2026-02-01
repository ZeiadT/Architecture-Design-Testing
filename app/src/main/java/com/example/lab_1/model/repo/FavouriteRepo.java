package com.example.lab_1.model.repo;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.lab_1.controller.repo.IFavouriteRepo;
import com.example.lab_1.core.database.AppDatabase;
import com.example.lab_1.model.datasource.local.LocalFavouriteDataSource;
import com.example.lab_1.model.dto.ProductDTO;

import java.util.List;

public class FavouriteRepo implements IFavouriteRepo {
    LocalFavouriteDataSource dataSource;

    public FavouriteRepo(Context context) {
        dataSource = AppDatabase.getInstance(context).getFavouritesDataSource();
    }

    @Override
    public LiveData<List<ProductDTO>> getAllFavourites() {
        return dataSource.getAllProducts();
    }

    @Override
    public void addFavourite(ProductDTO product) {
        new Thread(() -> dataSource.insertProduct(product)).start();


    }

    @Override
    public void removeFavourite(ProductDTO product) {

        new Thread(() -> dataSource.deleteProduct(product)).start();
    }
}
