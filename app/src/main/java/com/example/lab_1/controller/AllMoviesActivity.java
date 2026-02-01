package com.example.lab_1.controller;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_1.controller.repo.IFavouriteRepo;
import com.example.lab_1.model.repo.FavouriteRepo;
import com.example.lab_1.view.all_movies.ProductOnClickListener;
import com.example.lab_1.R;
import com.example.lab_1.controller.repo.IProductRepo;
import com.example.lab_1.model.dto.ProductDTO;
import com.example.lab_1.model.repo.ProductRepo;
import com.example.lab_1.view.all_movies.ProductAdapter;
import com.example.lab_1.view.all_movies.OnLoadProducts;

import java.util.List;

public class AllMoviesActivity extends AppCompatActivity {
    RecyclerView productsRV;
    ProgressBar CPI;
    TextView errorTV;
    IProductRepo productRepo;
    IFavouriteRepo favRepo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_movies);

        productRepo = new ProductRepo();
        favRepo = new FavouriteRepo(this);

        initUI();

        ProductOnClickListener onClickListener = product -> {
            favRepo.addFavourite(product);
        };

        ProductAdapter adapter = new ProductAdapter(onClickListener);
        productsRV.setAdapter(adapter);


        productRepo.getAllProducts(new OnLoadProducts() {
            @Override
            public void onSuccess(List<ProductDTO> products) {
                CPI.setVisibility(GONE);
                errorTV.setVisibility(GONE);
                adapter.setProducts(products);

            }

            @Override
            public void onFailure(String errorMsg) {
                errorTV.setText(errorMsg);

                CPI.setVisibility(GONE);
                productsRV.setVisibility(GONE);
                errorTV.setVisibility(VISIBLE);
            }
        });
    }

    void initUI() {
        CPI = findViewById(R.id.progress_circular);
        errorTV = findViewById(R.id.tv_error);
        productsRV = findViewById(R.id.rv_movies);
        CPI.setVisibility(VISIBLE);
    }
}