package com.example.lab_1.presentation.allmovies.view.activity;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_1.presentation.allmovies.interfaces.ProductOnClickListener;
import com.example.lab_1.R;
import com.example.lab_1.data.dto.ProductDTO;
import com.example.lab_1.presentation.allmovies.interfaces.OnLoadProducts;
import com.example.lab_1.presentation.allmovies.presenter.AllProductsPresenter;
import com.example.lab_1.presentation.allmovies.presenter.IAllProductPresenter;
import com.example.lab_1.presentation.allmovies.view.ProductAdapter;

import java.util.List;

public class AllProductsActivity extends AppCompatActivity implements IAllProductsView {
    RecyclerView productsRV;
    ProgressBar CPI;
    TextView errorTV;
    ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_movies);

        initUI();

        IAllProductPresenter presenter = new AllProductsPresenter(getApplicationContext(), this);

        adapter = new ProductAdapter(presenter::addProductToFavourites);
        productsRV.setAdapter(adapter);

        presenter.getAllProducts();
    }

    void initUI() {
        CPI = findViewById(R.id.progress_circular);
        errorTV = findViewById(R.id.tv_error);
        productsRV = findViewById(R.id.rv_movies);
    }

    @Override
    public void showLoadingIndicator() {
        CPI.setVisibility(VISIBLE);
        errorTV.setVisibility(VISIBLE);
    }

    @Override
    public void hideLoadingIndicator() {
        CPI.setVisibility(GONE);
        errorTV.setVisibility(GONE);
    }

    @Override
    public void onProductsLoaded(List<ProductDTO> products) {
        adapter.setProducts(products);
    }

    @Override
    public void onFailure(String errMsg) {
        errorTV.setText(errMsg);
        errorTV.setVisibility(VISIBLE);
    }
}