package com.example.lab_1.controller;

import static android.view.View.VISIBLE;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_1.R;
import com.example.lab_1.controller.repo.IFavouriteRepo;
import com.example.lab_1.model.dto.ProductDTO;
import com.example.lab_1.model.repo.FavouriteRepo;
import com.example.lab_1.view.favourites.FavouriteAdapter;
import com.example.lab_1.view.favourites.OnFavoriteClickListener;

import java.util.List;

public class FavActivity extends AppCompatActivity {
    RecyclerView favRecycler;
    FavouriteAdapter favAdapter;
    IFavouriteRepo repo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav_movies);

        repo = new FavouriteRepo(this);
        initUI();

        OnFavoriteClickListener onClickListener = product -> {
            repo.removeFavourite(product);

        };

        favAdapter = new FavouriteAdapter(onClickListener);
        favRecycler.setAdapter(favAdapter);

        LiveData<List<ProductDTO>> productsList =
        repo.getAllFavourites();

        productsList.observe(this, productDTOS -> {
            favAdapter.setProducts(productDTOS);

        });


    }

    void initUI() {
        favRecycler = findViewById(R.id.rvFavMovies);
    }
}